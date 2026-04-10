import { Routes } from '@angular/router';

export const routes: Routes = [
  {
    path: 'dashboard',
    loadComponent: () => import('./features/dashboard/dashboard').then(m => m.DashboardComponent),
    children: [
      { path: '', redirectTo: 'business-units', pathMatch: 'full' },
      { path: 'business-units', loadComponent: () => import('./features/business-units/business-units').then(m => m.BusinessUnits) },
      { path: 'risk-factors', loadComponent: () => import('./features/risk-factors/risk-factors').then(m => m.RiskFactors) },
      { path: 'exposures', loadComponent: () => import('./features/exposures/exposures').then(m => m.Exposures) },
    ]
  }
]