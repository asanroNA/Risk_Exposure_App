package com.skillstorm.risk_factor_exposure_manager.dto.response;

import java.time.LocalDate;

import com.skillstorm.risk_factor_exposure_manager.enums.ExposureLevel;
import com.skillstorm.risk_factor_exposure_manager.enums.MitigationStatus;
import com.skillstorm.risk_factor_exposure_manager.models.Exposure;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ExposureResponseDTO {
    @NotNull int id;
    @NotNull int businessUnitId;
    @NotNull int riskFactorId;
    @NotNull ExposureLevel exposureLevel;
    @NotBlank LocalDate assessmentDate;
    @NotNull MitigationStatus mitigationStatus;
    @NotBlank String mitigationNotes;
    
    
    
    public ExposureResponseDTO() {}
    
    public ExposureResponseDTO(@NotBlank int id, @NotBlank int businessUnitId, @NotBlank int riskFactorId,
            @NotNull ExposureLevel exposureLevel, @NotBlank LocalDate assessmentDate, @NotNull MitigationStatus mitigationStatus,
            @NotBlank String mitigationNotes) {
        this.id = id;
        this.businessUnitId = businessUnitId;
        this.riskFactorId = riskFactorId;
        this.exposureLevel = exposureLevel;
        this.assessmentDate = assessmentDate;
        this.mitigationStatus = mitigationStatus;
        this.mitigationNotes = mitigationNotes;
    }

    public static ExposureResponseDTO from(Exposure ex) {
        return new ExposureResponseDTO(
            ex.getId(), 
            ex.getBusinessUnit().getId(), 
            ex.getRiskFactor().getId(),
            ex.getExposureLevel(),
            ex.getAssessmentDate(),
            ex.getMitigationStatus(),
            ex.getMitigationNotes()
        );
    }






    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getBusinessUnitId() {
        return businessUnitId;
    }
    public void setBusinessUnitId(int businessUnitId) {
        this.businessUnitId = businessUnitId;
    }
    public int getRiskFactorId() {
        return riskFactorId;
    }
    public void setRiskFactorId(int riskFactorId) {
        this.riskFactorId = riskFactorId;
    }
    public ExposureLevel getExposureLevel() {
        return exposureLevel;
    }
    public void setExposureLevel(ExposureLevel exposureLevel) {
        this.exposureLevel = exposureLevel;
    }
    public LocalDate getAssessmentDate() {
        return assessmentDate;
    }
    public void setAssessmentDate(LocalDate assessmentDate) {
        this.assessmentDate = assessmentDate;
    }
    public MitigationStatus getMitigationStatus() {
        return mitigationStatus;
    }
    public void setMitigationStatus(MitigationStatus mitigationStatus) {
        this.mitigationStatus = mitigationStatus;
    }
    public String getMitigationNotes() {
        return mitigationNotes;
    }
    public void setMitigationNotes(String mitigationNotes) {
        this.mitigationNotes = mitigationNotes;
    }





    
}
