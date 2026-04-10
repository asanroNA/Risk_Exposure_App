import { Component, signal } from "@angular/core";
import { BusinessUnit } from "../../shared/models/BusinessUnit";
import { BusinessUnitService } from "../../core/services/BusinessUnitService";
import { FormBuilder, FormGroup, Validators } from "@angular/forms";
import { Division } from "../../shared/enums/Division";
import { Region } from "../../shared/enums/Region";
import { Status } from "../../shared/enums/Status";
import { ButtonModule } from "primeng/button";
import { InputTextModule } from "primeng/inputtext";
import { FormsModule } from "@angular/forms";
import { DialogModule } from "primeng/dialog";
import { ReactiveFormsModule } from "@angular/forms";
import { DividerModule } from "primeng/divider";
import { PrimeIcons } from "primeng/api";
import { FloatLabel } from "primeng/floatlabel";
import { Select } from "primeng/select";
import { Card } from "primeng/card";
import { DeleteConfirmationModal } from "../../components/header/delete-confirmation-modal/delete-confirmation-modal";



@Component({
    selector: "app-business-units",
    imports: [ButtonModule, InputTextModule, FormsModule, DialogModule,
    ReactiveFormsModule, DividerModule, FloatLabel, Select, Card, DeleteConfirmationModal],
    templateUrl: "./business-units.html",
})

export class BusinessUnits {
    
    /** ICONS + MISC */
    trashIcon = PrimeIcons.TRASH;
    editIcon = PrimeIcons.PENCIL;
    Status = Status;
    /******************************* */

    allBusinessUnits = signal<BusinessUnit[]>([]);

    showDetailDialog = signal<boolean>(false);
    showFormDialog = signal<boolean>(false);
    showDeleteDialog = signal<boolean>(false);
    selectedBusinessUnit = signal<BusinessUnit | null>(null);

    // getting keys for enums
    divisionOptions = Object.values(Division);
    regionOptions = Object.values(Region);
    statusOptions = Object.values(Status);

    form!: FormGroup;

    searchQuery = signal('');


    constructor(
        private businessUnitService: BusinessUnitService,
        private formBuilder: FormBuilder
    ) { }


    ngOnInit(): void {
        this.loadBusinessUnits();

        this.form = this.formBuilder.group({
            name:           ["", [Validators.required]],
            division:       [null, Validators.required],
            region:         [null, Validators.required],
            status:         [null, Validators.required],
        });
    }

    /** 
     * Used for querying data, uses two way binding
     */
    filteredUnits() {
        const q = this.searchQuery().toLowerCase();
        return this.allBusinessUnits().filter(bu =>
            bu.name.toLowerCase().includes(q) ||
            bu.division.toLowerCase().includes(q) ||
            bu.region.toLowerCase().includes(q) ||
            bu.status.toLowerCase().includes(q)
    );
}


    loadBusinessUnits(): void {
        this.businessUnitService.getBusinessUnits().subscribe({
            next: (data) => { 
                this.allBusinessUnits.set(data); 
                console.log (this.allBusinessUnits());
            },
            error: (err) => { console.error(err); }
            // implement a toast/notification service
        })
        
    }


    saveBusinessUnit() {
        if(this.form.invalid) {
            return;
        }

        const {name, division, region, status, activeExposure} = this.form.value;
       
        const divisionKey= Object.entries(Division).find(([, val]) => val === division)?.[0];
        const regionKey = Object.entries(Region).find(([, val]) => val === region)?.[0];
        const statusKey = Object.entries(Status).find(([, val]) => val === status)?.[0];
       
        const payload: BusinessUnit = {
            name,
            division: divisionKey as Division,
            region: regionKey as Region,
            status: statusKey as Status,
            activeExposure,
        }

        if (this.selectedBusinessUnit() === null) {
            this.businessUnitService.createBusinessUnit(payload).subscribe({
                next: (data) => {
                    this.allBusinessUnits.update((currentList) => [...currentList, data]);

                    this.showFormDialog.set(false);
                },
                error: (err) => {
                    console.error(err);
                }
            });
        }
        else {
            payload.id = this.selectedBusinessUnit()!.id;
            this.businessUnitService.updateBusinessUnit(payload!.id!, payload).subscribe({
                next: (data) => {
                    this.allBusinessUnits.update((currentList) => currentList.map( bu => bu.id === data.id ? data : bu));
                    this.showFormDialog.set(false);
                },
                error: (err) => {
                    console.error(err);
                }
            });
        }
    }


    handleCreateBusinessUnit() {
    this.selectedBusinessUnit.set(null);

    this.form.setValue({
        name:     "",
        division: null,
        region:   null,
        status:   null,
    });

        this.showFormDialog.set(true);
    }

    handleViewBusinessUnit(bu: BusinessUnit) {
        this.selectedBusinessUnit.set(bu);
        this.showDetailDialog.set(true);

    }


    handleUpdateBusinessUnit(bu: BusinessUnit) {
        this.selectedBusinessUnit.set(bu);

        this.form.setValue({
            name:     bu.name,
            division: Division[bu.division as string as keyof typeof Division],
            region:   Region[bu.region as string as keyof typeof Region],
            status:   Status[bu.status as string as keyof typeof Status]
        });

        this.showFormDialog.set(true);
    }
 

    handleDeleteBusinessUnit(bu: BusinessUnit) {
        this.selectedBusinessUnit.set(bu);
        this.showDeleteDialog.set(true);
    }


    deleteBusinessUnit() {
        if (this.selectedBusinessUnit() === null || this.selectedBusinessUnit()!.id === null) {
            return;
        }

        this.businessUnitService.deleteBusinessUnit(this.selectedBusinessUnit()!.id!).subscribe({
            next: () => {
                this.allBusinessUnits.update((currentList) => currentList.filter(bu => bu.id !== this.selectedBusinessUnit()!.id));
                this.showDeleteDialog.set(false);
            },
            error: (err) => {
                console.error(err);
                this.showDeleteDialog.set(false);
            }
        });
    }

}