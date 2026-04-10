package com.skillstorm.risk_factor_exposure_manager.dto.request;

import java.time.LocalDate;
import com.skillstorm.risk_factor_exposure_manager.enums.ExposureLevel;
import com.skillstorm.risk_factor_exposure_manager.enums.MitigationStatus;

import jakarta.validation.constraints.NotNull;

public record ExposureRequestDTO(
    
    @NotNull int businessUnitId,
    @NotNull int riskFactorId,
    @NotNull ExposureLevel exposureLevel,
    @NotNull LocalDate assessmentDate,
    @NotNull MitigationStatus mitigationStatus,
    String mitigationNotes
    
) {}
