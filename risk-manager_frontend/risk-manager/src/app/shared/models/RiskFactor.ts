import { RiskCategory } from "../enums/RiskCategory";
import { SeverityLevel } from "../enums/SeverityLevel";

export interface RiskFactor {
    id?: number;
    name: string;
    riskCategory: RiskCategory;
    severityLevel: SeverityLevel;
    description: string;
}