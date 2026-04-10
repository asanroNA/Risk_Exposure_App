package com.skillstorm.risk_factor_exposure_manager.dto.request;


import com.skillstorm.risk_factor_exposure_manager.enums.RiskCategory;
import com.skillstorm.risk_factor_exposure_manager.enums.SeverityLevel;
import com.skillstorm.risk_factor_exposure_manager.models.RiskFactor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RiskFactorRequestDTO(
    @NotBlank(message = "Name is required")
    String name,

    @NotNull(message = "Risk category is required")
    RiskCategory riskCategory,

    @NotNull(message = "Severity level is required")
    SeverityLevel severityLevel,

    String description
) {


    public RiskFactor toEntity() {
        return new RiskFactor(this.name, this.riskCategory, this.severityLevel, this.description);
    }
}
    
