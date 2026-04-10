import { Component, signal } from "@angular/core";
import { RiskFactor } from "../../shared/models/RiskFactor";
import { RiskFactorService } from "../../core/services/RiskFactorService";
import { FormBuilder, FormGroup, Validators } from "@angular/forms";
import { RiskCategory } from "../../shared/enums/RiskCategory";
import { SeverityLevel } from "../../shared/enums/SeverityLevel";
import { ButtonModule } from "primeng/button";
import { InputTextModule } from "primeng/inputtext";
import { FormsModule } from "@angular/forms";
import { DialogModule } from "primeng/dialog";
import { ReactiveFormsModule } from "@angular/forms";
import { DividerModule } from "primeng/divider";
import { PrimeIcons } from "primeng/api";
import { FloatLabel } from "primeng/floatlabel";
import { Select } from "primeng/select";
import { TextareaModule } from "primeng/textarea";
import { DeleteConfirmationModal } from "../../components/header/delete-confirmation-modal/delete-confirmation-modal";



@Component({
	selector: "app-risk-factors",
	imports: [ButtonModule, InputTextModule, FormsModule, DialogModule,
			ReactiveFormsModule, DividerModule, FloatLabel, Select, TextareaModule,
			DeleteConfirmationModal],
	templateUrl: "./risk-factors.html",
})
export class RiskFactors {
    

	/** ICONS + MISC */
	trashIcon = PrimeIcons.TRASH;
	editIcon  = PrimeIcons.PENCIL;
	RiskCategory  = RiskCategory;
	SeverityLevel = SeverityLevel;
	/******************************* */

	allRiskFactors = signal<RiskFactor[]>([]);

	showDetailDialog = signal<boolean>(false);
	showFormDialog   = signal<boolean>(false);
	showDeleteDialog = signal<boolean>(false);
	selectedRiskFactor = signal<RiskFactor | null>(null);

	// Filter signals
	searchQuery    = signal('');
	filterCategory = signal<RiskCategory | null>(null);
	filterSeverity = signal<SeverityLevel | null>(null);

	categoryOptions = Object.values(RiskCategory);
	severityOptions = Object.values(SeverityLevel);

	form!: FormGroup;

	constructor(
		private riskFactorService: RiskFactorService,
		private formBuilder: FormBuilder
	) { }


	ngOnInit(): void {
		this.loadRiskFactors();

		this.form = this.formBuilder.group({
			name:          ["", [Validators.required]],
			riskCategory:  [null, Validators.required],
			severityLevel: [null, Validators.required],
			description:   ["", [Validators.required]],
		});
	}


	filteredRiskFactors() {
		const q = this.searchQuery().toLowerCase().trim();
		const cat = this.filterCategory();
		const sev = this.filterSeverity();

		if (q) {
			return this.allRiskFactors().filter(rf =>
				rf.name.toLowerCase().includes(q) ||
				rf.riskCategory.toLowerCase().includes(q) ||
				rf.severityLevel.toLowerCase().includes(q)
			);
		}

		return this.allRiskFactors().filter(rf => {
			const matchesCategory = cat ? rf.riskCategory.toLowerCase() === cat.toLowerCase() : true;
			const matchesSeverity = sev ? rf.severityLevel.toLowerCase() === sev.toLowerCase() : true;
			return matchesCategory && matchesSeverity;
		});
	}


	loadRiskFactors(): void {
		this.riskFactorService.getRiskFactors().subscribe({
			next: (data) => { this.allRiskFactors.set(data); },
			error: (err)  => { console.error(err); }
		});
	}


    saveRiskFactor() {
        if (this.form.invalid) return;

        const { name, riskCategory, severityLevel, description } = this.form.value;

        const categoryKey = Object.entries(RiskCategory).find(([, val]) => val === riskCategory)?.[0];
        const severityKey = Object.entries(SeverityLevel).find(([, val]) => val === severityLevel)?.[0];

        const payload: RiskFactor = {
            name,
            riskCategory:  categoryKey as RiskCategory,
            severityLevel: severityKey as SeverityLevel,
            description,
        };

        if (this.selectedRiskFactor() === null) {
            this.riskFactorService.createRiskFactor(payload).subscribe({
                next: (data) => {
                    this.allRiskFactors.update(list => [...list, data]);
                    this.showFormDialog.set(false);
                },
                error: (err) => { console.error(err); }
            });
        } else {
            payload.id = this.selectedRiskFactor()!.id;
            this.riskFactorService.updateRiskFactor(payload.id!, payload).subscribe({
                next: (data) => {
                    this.allRiskFactors.update(list => list.map(rf => rf.id === data.id ? data : rf));
                    this.showFormDialog.set(false);
                },
                error: (err) => { console.error(err); }
            });
        }
    }


	handleCreateRiskFactor() {
		this.selectedRiskFactor.set(null);
		this.form.setValue({ name: "", riskCategory: null, severityLevel: null, description: "" });
		this.showFormDialog.set(true);
	}


    handleViewRiskFactor(rf: RiskFactor) {
        this.selectedRiskFactor.set(rf);
        this.showDetailDialog.set(true);
    }


    handleUpdateRiskFactor(rf: RiskFactor) {
        this.selectedRiskFactor.set(rf);
        this.form.setValue({
            name:          rf.name,
            riskCategory:  RiskCategory[rf.riskCategory as string as keyof typeof RiskCategory],
            severityLevel: SeverityLevel[rf.severityLevel as string as keyof typeof SeverityLevel],
            description:   rf.description,
        });
        this.showFormDialog.set(true);
    }


    handleDeleteRiskFactor(rf: RiskFactor) {
        this.selectedRiskFactor.set(rf);
        this.showDeleteDialog.set(true);
    }


    deleteRiskFactor() {
        if (this.selectedRiskFactor() === null || this.selectedRiskFactor()!.id === null) return;

        this.riskFactorService.deleteRiskFactor(this.selectedRiskFactor()!.id!).subscribe({
            next: () => {
                this.allRiskFactors.update(list => list.filter(rf => rf.id !== this.selectedRiskFactor()!.id));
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
        this.filterCategory.set(null);
        this.filterSeverity.set(null);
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