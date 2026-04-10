package com.skillstorm.risk_factor_exposure_manager.dto.request;

import com.skillstorm.risk_factor_exposure_manager.enums.Division;
import com.skillstorm.risk_factor_exposure_manager.enums.Region;
import com.skillstorm.risk_factor_exposure_manager.enums.Status;
import com.skillstorm.risk_factor_exposure_manager.models.BusinessUnit;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BusinessUnitRequestDTO(

    @NotBlank(message = "Name is required")
    String name,

    @NotNull(message = "Division is required")
    Division division,

    @NotNull(message = "Region is required")
    Region region,

    @NotNull(message = "Status is required")
    Status status
    
) {

    // Maps DTO to BusinessUnit entity
    public BusinessUnit toEntity() {
        return new BusinessUnit(this.name, this.division, this.region, this.status);
    }
}