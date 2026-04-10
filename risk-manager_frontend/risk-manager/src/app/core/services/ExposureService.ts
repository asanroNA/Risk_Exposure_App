import { Injectable } from "@angular/core";
import { environment } from "../../../environments/environments";
import { HttpClient } from "@angular/common/http";
import { Exposure } from "../../shared/models/Exposures";
import { catchError, Observable, throwError } from "rxjs";

@Injectable({ providedIn: 'root' })
export class ExposureService {

    private readonly URL = `${environment.baseApiUrl}/exposures`;

    constructor(private http: HttpClient) {}

    getExposures(): Observable<Exposure[]> {
        return this.http.get<Exposure[]>(this.URL)
            .pipe(catchError(() => throwError(() => new Error("Failed to load Exposures."))));
    }

    getExposuresByBusinessUnit(businessUnitId: number): Observable<Exposure[]> {
        return this.http.get<Exposure[]>(`${this.URL}?businessUnitId=${businessUnitId}`)
            .pipe(catchError(() => throwError(() => new Error("Failed to load Exposures."))));
    }

    createExposure(exposure: Exposure): Observable<Exposure> {
        return this.http.post<Exposure>(this.URL, exposure)
            .pipe(catchError(() => throwError(() => new Error("Failed to create Exposure."))));
    }

    updateExposure(id: number, exposure: Exposure): Observable<Exposure> {
        return this.http.put<Exposure>(`${this.URL}/${id}`, exposure)
            .pipe(catchError(() => throwError(() => new Error("Failed to update Exposure."))));
    }

    deleteExposure(id: number): Observable<void> {
        return this.http.delete<void>(`${this.URL}/${id}`)
            .pipe(catchError(() => throwError(() => new Error("Failed to delete Exposure."))));
    }
}