import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { environment } from "../../../environments/environments";
import { catchError, Observable, throwError } from "rxjs";
import { BusinessUnit } from "../../shared/models/BusinessUnit";
import { errorContext } from "rxjs/internal/util/errorContext";

@Injectable({providedIn: "root"})
export class BusinessUnitService {

    private readonly URL = `${environment.baseApiUrl}/business-units`;

    constructor(
        private http:HttpClient 
    ) {}


    getBusinessUnits(): Observable<BusinessUnit[]> {
        return this.http.get<BusinessUnit[]>(this.URL)
            .pipe(
                catchError(() => throwError( () => new Error("Failed to load Business Units")))
            )
    }

    createBusinessUnit(bu: BusinessUnit): Observable<BusinessUnit> {
        return this.http.post<BusinessUnit>(this.URL, bu)
            .pipe(
                catchError( () => throwError(() => new Error("Failed to create Business Unit.")))
            )
    }

    updateBusinessUnit(id: number, bu: BusinessUnit): Observable<BusinessUnit> {
        return this.http.put<BusinessUnit>(`${this.URL}/${id}`, bu)
            .pipe(
                catchError(() => throwError(() => new Error("Failed to update Business Unit.")))
            )
    }

    deleteBusinessUnit(id: number): Observable<void> {
        return this.http.delete<void>(`${this.URL}/${id}`)
            .pipe(
                catchError(() => throwError(() => new Error("Failed to delete Business Unit.")))
            )
    }

}