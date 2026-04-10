import { Component } from "@angular/core";

@Component({
    selector: 'app-header',
    imports: [],
    template:`
        <header class= "bg-[#080808] border-b sticky border-b-green-glow"> 
            <div class=" flex items-center justify-between px-6 py-0 h-14 max-w-350 mx-auto w-full">
                <div class=" flex items-center gap-12"> 
                    <h1>>_ RISK_MANAGEMENT_SYS</h1>
                </div>
            </div>
        </header>
    
    `,
})
export class HeaderComponent {}