
import { ExposureLevel } from "../enums/ExposureLevel";
import { MitigationStatus } from "../enums/MitigationStatus";
 
export interface Exposure {
    id?: number;
    businessUnitId: number;
    riskFactorId: number;
    exposureLevel: ExposureLevel;
    assessmentDate: string;
    mitigationStatus: MitigationStatus;
    mitigationNotes: string;
}
 