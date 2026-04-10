package com.skillstorm.risk_factor_exposure_manager.models;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.SQLRestriction;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.skillstorm.risk_factor_exposure_manager.enums.RiskCategory;
import com.skillstorm.risk_factor_exposure_manager.enums.SeverityLevel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "risk_factor")
@SQLRestriction("deleted = false")
public class RiskFactor {
    

    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @NotBlank
    @Column
    private String name;

    @NotNull
    @Column(name = "risk_category")
    @Enumerated(EnumType.STRING)
    private RiskCategory riskCategory;

    @NotNull
    @Column(name = "severity_level")
    @Enumerated(EnumType.STRING)
    private SeverityLevel severityLevel;


    @Column(columnDefinition = "TEXT")
    private String description;

    @Column
    private Boolean deleted = false;


    @JsonIgnore
    @OneToMany(targetEntity = Exposure.class, mappedBy = "riskFactor")
    private List<Exposure> exposures = new ArrayList<>();

    /* Constructors */
    public RiskFactor(){}
    
    public RiskFactor(@NotBlank int id, @NotBlank String name, @NotBlank RiskCategory riskCategory,
            @NotBlank SeverityLevel severityLevel, String description, List<Exposure> exposures) {
        this.id = id;
        this.name = name;
        this.riskCategory = riskCategory;
        this.severityLevel = severityLevel;
        this.description = description;
        this.exposures = exposures;
    }

   public RiskFactor(@NotBlank String name, @NotNull RiskCategory riskCategory, @NotNull SeverityLevel severityLevel,
            String description) {
        this.name = name;
        this.riskCategory = riskCategory;
        this.severityLevel = severityLevel;
        this.description = description;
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

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }

    @Override
    public String toString() {
        return "RiskFactor [id=" + id + ", name=" + name + ", riskCategory=" + riskCategory + ", severityLevel="
                + severityLevel + ", description=" + description + ", exposures=" + exposures + "]";
    }


}
