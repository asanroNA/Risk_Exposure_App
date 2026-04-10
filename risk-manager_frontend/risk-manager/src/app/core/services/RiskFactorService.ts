import { Injectable } from "@angular/core";
import { environment } from "../../../environments/environments";
import { HttpClient } from "@angular/common/http";
import { RiskFactor } from "../../shared/models/RiskFactor";
import { catchError, Observable, throwError } from "rxjs";

@Injectable({ providedIn: 'root' })
export class RiskFactorService {

	private readonly URL = `${environment.baseApiUrl}/risk-factors`;

	constructor(
		private http:HttpClient 
	) {}

	getRiskFactors(): Observable<RiskFactor[]> {
	return this.http.get<RiskFactor[]>(this.URL)
		.pipe(catchError(() => throwError(() => new Error("Failed to load Risk Factors."))));
	}

	createRiskFactor(riskFactor: RiskFactor): Observable<RiskFactor> {
	return this.http.post<RiskFactor>(this.URL, riskFactor)
		.pipe(catchError(() => throwError(() => new Error("Failed to create Risk Factor."))));
	}

	updateRiskFactor(id: number, riskFactor: RiskFactor): Observable<RiskFactor> {
	return this.http.put<RiskFactor>(`${this.URL}/${id}`, riskFactor)
		.pipe(catchError(() => throwError(() => new Error("Failed to update Risk Factor."))));
	}

	deleteRiskFactor(id: number): Observable<void> {
	return this.http.delete<void>(`${this.URL}/${id}`)
		.pipe(catchError(() => throwError(() => new Error("Failed to delete Risk Factor."))));
	}

}