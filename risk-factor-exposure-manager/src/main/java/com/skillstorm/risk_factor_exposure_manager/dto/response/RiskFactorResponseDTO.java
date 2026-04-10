package com.skillstorm.risk_factor_exposure_manager.dto.response;

import com.skillstorm.risk_factor_exposure_manager.enums.RiskCategory;
import com.skillstorm.risk_factor_exposure_manager.enums.SeverityLevel;
import com.skillstorm.risk_factor_exposure_manager.models.RiskFactor;

public class RiskFactorResponseDTO {
    private int id;
    private String name;
    private RiskCategory riskCategory;
    private SeverityLevel severityLevel;
    private String description;
    

    public RiskFactorResponseDTO() {
    }

    public RiskFactorResponseDTO(int id, String name, RiskCategory riskCategory, SeverityLevel severityLevel,
            String description) {
        this.id = id;
        this.name = name;
        this.riskCategory = riskCategory;
        this.severityLevel = severityLevel;
        this.description = description;
    }


    public static RiskFactorResponseDTO from(RiskFactor rf) {
        return new RiskFactorResponseDTO(rf.getId(), rf.getName(), rf.getRiskCategory(), rf.getSeverityLevel(), rf.getDescription());
    }

    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public RiskCategory getRiskCategory() {
        return riskCategory;
    }

    public void setRiskCategory(RiskCategory riskCategory) {
        this.riskCategory = riskCategory;
    }

    public SeverityLevel getSeverityLevel() {
        return severityLevel;
    }

    public void setSeverityLevel(SeverityLevel severityLevel) {
        this.severityLevel = severityLevel;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    

    

}
