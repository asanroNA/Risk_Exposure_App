import { Component, signal } from "@angular/core";
import { Exposure } from "../../shared/models/Exposures";
import { ExposureService } from "../../core/services/ExposureService";
import { FormBuilder, FormGroup, Validators } from "@angular/forms";
import { ExposureLevel } from "../../shared/enums/ExposureLevel";
import { MitigationStatus } from "../../shared/enums/MitigationStatus";
import { ButtonModule } from "primeng/button";
import { InputTextModule } from "primeng/inputtext";
import { FormsModule } from "@angular/forms";
import { DialogModule } from "primeng/dialog";
import { ReactiveFormsModule } from "@angular/forms";
import { DividerModule } from "primeng/divider";
import { PrimeIcons } from "primeng/api";
import { FloatLabel } from "primeng/floatlabel";
import { Select, SelectClasses } from "primeng/select";
import { TextareaModule } from "primeng/textarea";
import { DatePickerModule } from "primeng/datepicker";
import { DeleteConfirmationModal } from "../../components/header/delete-confirmation-modal/delete-confirmation-modal";
import { BusinessUnit } from "../../shared/models/BusinessUnit";
import { RiskFactor } from "../../shared/models/RiskFactor";
import { forkJoin } from "rxjs";
import { RiskFactorService } from "../../core/services/RiskFactorService";
import { BusinessUnitService } from "../../core/services/BusinessUnitService";
import { SeverityLevel } from "../../shared/enums/SeverityLevel";
import { Status } from "../../shared/enums/Status";

@Component({
    selector: "app-exposures",
    imports: [ButtonModule, InputTextModule, FormsModule, DialogModule,
        ReactiveFormsModule, DividerModule, FloatLabel, Select, TextareaModule,
        DatePickerModule, DeleteConfirmationModal],
    templateUrl: "./exposures.html",
})
export class Exposures {

    /** ICONS + MISC */
    trashIcon = PrimeIcons.TRASH;
    editIcon  = PrimeIcons.PENCIL;
    ExposureLevel   = ExposureLevel;
    MitigationStatus = MitigationStatus;
    
    allBusinessUnits = signal<BusinessUnit[]>([]);
    allRiskFactors   = signal<RiskFactor[]>([]);
    allExposures = signal<Exposure[]>([]);

    showInactiveUnitDialog = signal<boolean>(false);
    showDetailDialog   = signal<boolean>(false);
    showFormDialog     = signal<boolean>(false);
    showDeleteDialog   = signal<boolean>(false);
    selectedExposure   = signal<Exposure | null>(null);

    // Filter signals
    searchQuery          = signal('');
    filterExposureLevel  = signal<ExposureLevel | null>(null);
    filterMitigation     = signal<MitigationStatus | null>(null);

    // Enum options
    exposureLevelOptions  = Object.values(ExposureLevel);
    mitigationOptions     = Object.values(MitigationStatus);

    form!: FormGroup;

    constructor(
        private exposureService:     ExposureService,
        private riskFactorService:   RiskFactorService,
        private businessUnitService: BusinessUnitService,
        private formBuilder: FormBuilder
    ) { }


    ngOnInit(): void {
        this.loadAll();

        this.form = this.formBuilder.group({
            businessUnitId:  [null, Validators.required],
            riskFactorId:    [null, Validators.required],
            exposureLevel:   [null, Validators.required],
            assessmentDate:  [null, Validators.required],
            mitigationStatus:[null, Validators.required],
            mitigationNotes: ["",  Validators.required],
        });
    }


    filteredExposures() {
        const q   = this.searchQuery().toLowerCase().trim();
        const lvl = this.filterExposureLevel();
        const mit = this.filterMitigation();

        if (q) {
            return this.allExposures().filter(e =>
                e.exposureLevel.toLowerCase().includes(q) ||
                e.mitigationStatus.toLowerCase().includes(q) ||
                e.mitigationNotes.toLowerCase().includes(q)
            );
        }

        return this.allExposures().filter(e => {
            const matchesLevel      = lvl ? e.exposureLevel.toLowerCase()    === lvl.toLowerCase()    : true;
            const matchesMitigation = mit ? e.mitigationStatus.toLowerCase() === mit.toLowerCase() : true;
            return matchesLevel && matchesMitigation;
        });
    }


    loadExposures(): void {
        this.exposureService.getExposures().subscribe({
            next: (data) => { this.allExposures.set(data); },
            error: (err)  => { console.error(err); }
        });
    }


    saveExposure() {
        if (this.form.invalid) return;

        const { businessUnitId, riskFactorId, exposureLevel,
                assessmentDate, mitigationStatus, mitigationNotes } = this.form.value;

        // Handle duplicate cases
        const selectedUnit = this.getBusinessUnit(businessUnitId);
        if (selectedUnit?.status.toUpperCase() === 'INACTIVE') {
            this.showInactiveUnitDialog.set(true);
            return;
        } 

        const exposureLevelKey   = Object.entries(ExposureLevel).find(([, val]) => val === exposureLevel)?.[0];
        const mitigationKey      = Object.entries(MitigationStatus).find(([, val]) => val === mitigationStatus)?.[0];

        const date = assessmentDate instanceof Date
            ? assessmentDate.toISOString().split('T')[0]
            : assessmentDate;

        const payload: Exposure = {
            businessUnitId,
            riskFactorId,
            exposureLevel:   exposureLevelKey  as ExposureLevel,
            assessmentDate:  date,
            mitigationStatus: mitigationKey    as MitigationStatus,
            mitigationNotes,
        };

        if (this.selectedExposure() === null) {
            this.exposureService.createExposure(payload).subscribe({
                next: (data) => {
                    this.allExposures.update(list => [...list, data]);
                    this.showFormDialog.set(false);
                },
                error: (err) => { console.error(err); }
            });
        } else {
            payload.id = this.selectedExposure()!.id;
            this.exposureService.updateExposure(payload.id!, payload).subscribe({
                next: (data) => {
                    this.allExposures.update(list => list.map(e => e.id === data.id ? data : e));
                    this.showFormDialog.set(false);
                },
                error: (err) => { console.error(err); }
            });
        }
    }


    handleCreateExposure() {
        this.selectedExposure.set(null);
        this.form.setValue({
            businessUnitId:   null,
            riskFactorId:     null,
            exposureLevel:    null,
            assessmentDate:   null,
            mitigationStatus: null,
            mitigationNotes:  "",
        });
        this.showFormDialog.set(true);
    }


    handleViewExposure(e: Exposure) {
        this.selectedExposure.set(e);
        this.showDetailDialog.set(true);
    }


    handleUpdateExposure(e: Exposure) {
        this.selectedExposure.set(e);
        this.form.setValue({
            businessUnitId:  e.businessUnitId,
            riskFactorId:    e.riskFactorId,
            exposureLevel:   ExposureLevel[e.exposureLevel as string as keyof typeof ExposureLevel],
            assessmentDate:  new Date(e.assessmentDate),
            mitigationStatus: MitigationStatus[e.mitigationStatus as string as keyof typeof MitigationStatus],
            mitigationNotes: e.mitigationNotes,
        });
        this.showFormDialog.set(true);
    }


    handleDeleteExposure(e: Exposure) {
        this.selectedExposure.set(e);
        this.showDeleteDialog.set(true);
    }


    deleteExposure() {
        if (this.selectedExposure() === null || this.selectedExposure()!.id == null) return;

        this.exposureService.deleteExposure(this.selectedExposure()!.id!).subscribe({
            next: () => {
                this.allExposures.update(list => list.filter(e => e.id !== this.selectedExposure()!.id));
                this.showDeleteDialog.set(false);
            },
            error: (err) => {
                console.error(err);
                this.showDeleteDialog.set(false);
            }
        });
    }


    clearFilters() {
        this.searchQuery.set('');
        this.filterExposureLevel.set(null);
        this.filterMitigation.set(null);
    }



    // Waits for all three to load before continuing
    loadAll(): void {
        forkJoin({
            exposures:  this.exposureService.getExposures(),
            riskFactors: this.riskFactorService.getRiskFactors(),
            businessUnits: this.businessUnitService.getBusinessUnits(),
        }).subscribe({
            next: ({exposures, businessUnits, riskFactors}) => {
                this.allExposures.set(exposures);
                this.allBusinessUnits.set(businessUnits);
                this.allRiskFactors.set(riskFactors);
            }, 
            error: (err) => console.error(err),
        })
    }

    /** Helper functions to return a given unit/factor 
     * - used for populating info on cards
    */
    getBusinessUnit(id: number): BusinessUnit | undefined {
        return this.allBusinessUnits().find(bu => bu.id === id);
    }

    getRiskFactor(id: number): RiskFactor | undefined {
        return this.allRiskFactors().find(rf => rf.id === id);
    }

    exposureLevelClass(level: string): string {
        switch (level?.toUpperCase()) {
            case 'LOW':    return 'text-green';
            case 'MEDIUM': return 'text-warning';
            case 'HIGH':   return 'text-danger';
            default:       return 'text-text-muted';
        }
    }


    mitigationClass(status: string): string {
        switch (status?.toUpperCase()) {
            case 'RESOLVED':    return 'text-green';
            case 'IN_PROGRESS': return 'text-warning';
            case 'NOT_STARTED': return 'text-danger';
            default:            return 'text-text-muted';
        }
    }

    severityClass(level: SeverityLevel): string {
            
        switch (level?.toString().toUpperCase()) {
            case 'LOW':      return 'text-green';
            case 'MEDIUM':   return 'text-warning';
            case 'HIGH':     return 'text-orange-400';
            case 'CRITICAL': return 'text-danger';
            default:         return 'text-text-muted';
        }
    }
}