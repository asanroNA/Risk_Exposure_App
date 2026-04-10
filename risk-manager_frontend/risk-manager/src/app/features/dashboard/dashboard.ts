import { Component, inject, Inject } from "@angular/core";
import { TabsModule } from "primeng/tabs";
import { MenuItem } from "primeng/api";
import { Router, RouterOutlet } from "@angular/router";



@Component({
    selector: `app-dashboard`,
    imports: [RouterOutlet ,TabsModule],
    template: `
        <div class="dashboard flex flex-col max-w-350 w-full mx-auto my-5 px-3 bg-bg">
            <p-tabs style="">
                <p-tablist class ="font-mono border text-text-bright">
                    <p-tab class=" text-text-bright font-bold " (click)="router.navigate(['/dashboard/business-units'])">Business Units</p-tab>
                    <p-tab class=" text-text-bright font-bold " (click)="router.navigate(['/dashboard/risk-factors'])">Risk Factors</p-tab>
                    <p-tab class=" text-text-bright font-bold " (click)="router.navigate(['/dashboard/exposures'])"> Exposures </p-tab>
                </p-tablist>
            </p-tabs>
            <div class="bg-surface border border-border min-h-120">
                <router-outlet />
            </div>
        </div>
    `,
    styles: [`
        :host ::ng-deep .p-tablist {
            border: none !important;
            align-items: center !important;
            display: flex !important;
            width: 100% !important;
            
        }

        :host ::ng-deep .p-tab {
            border: none !important;
            border-bottom: 1px solid transparent !important;
            border-right: 1px solid var(--color-border) !important;
            padding: 0.5rem 0.5rem !important;
            align-items: center !important;
            flex: 1 !important;
            text-align: center !important;
            justify-content: center !important; 
        }
            :host ::ng-deep .p-tab-active {
            border-bottom-color: var(--color-green) !important;
        }

        :host ::ng-deep .p-tab:hover {
            background-color:  rgba(255, 255, 255, 0.1) !important;
        }
        :host ::ng-deep .p-tablist-active-bar {
            background-color: var(--color-green) !important;
            display: none !important;
        }

`]
})
export class DashboardComponent{
    router = inject(Router);
}





    