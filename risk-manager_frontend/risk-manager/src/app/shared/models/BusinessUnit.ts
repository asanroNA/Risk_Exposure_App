import { Division } from "../enums/Division";
import { Region } from "../enums/Region";
import { Status } from "../enums/Status";
import { MitigationStatus } from "../enums/MitigationStatus";


export interface BusinessUnit {
    id?:  number;
    name: string;
    division: Division;
    region: Region;
    status: Status;
    activeExposure: number;
}