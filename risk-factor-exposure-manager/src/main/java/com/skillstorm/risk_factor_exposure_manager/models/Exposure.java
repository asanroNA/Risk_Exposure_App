package com.skillstorm.risk_factor_exposure_manager.models;

import java.time.LocalDate;

import org.hibernate.annotations.SQLRestriction;

import com.skillstorm.risk_factor_exposure_manager.enums.ExposureLevel;
import com.skillstorm.risk_factor_exposure_manager.enums.MitigationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "exposure")
@SQLRestriction("deleted = false")
public class Exposure {

    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "business_unit_id")
    private BusinessUnit businessUnit;
    
    @ManyToOne
    @JoinColumn(name = "risk_factor_id")
    private RiskFactor riskFactor;

    @Enumerated(EnumType.STRING)
    private ExposureLevel exposureLevel;

    @Column(name = "assessment_date")
    private LocalDate assessmentDate;

    @Column
    @Enumerated(EnumType.STRING)
    private MitigationStatus mitigationStatus = MitigationStatus.NOT_STARTED;

    @Column(name = "mitigation_notes", columnDefinition = "TEXT")
    private String mitigationNotes;
    
    @Column
    private Boolean deleted = false;
    
    
    /** Constructors */
    public Exposure(){}

    public Exposure(BusinessUnit businessUnit, RiskFactor riskFactor, ExposureLevel exposureLevel,
            LocalDate assessmentDate, MitigationStatus mitigationStatus, String mitigationNotes) {
        this.businessUnit = businessUnit;
        this.riskFactor = riskFactor;
        this.exposureLevel = exposureLevel;
        this.assessmentDate = assessmentDate;
        this.mitigationStatus = mitigationStatus;
        this.mitigationNotes = mitigationNotes;
    }




    /** Setters & Getters */
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BusinessUnit getBusinessUnit() {
        return businessUnit;
    }

    public void setBusinessUnit(BusinessUnit businessUnit) {
        this.businessUnit = businessUnit;
    }

    public RiskFactor getRiskFactor() {
        return riskFactor;
    }

    public void setRiskFactor(RiskFactor riskFactor) {
        this.riskFactor = riskFactor;
    }

    public MitigationStatus getMitigationStatus() {
        return mitigationStatus;
    }

    public void setMitigationStatus(MitigationStatus mitigationStatus) {
        this.mitigationStatus = mitigationStatus;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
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

    public String getMitigationNotes() {
        return mitigationNotes;
    }

    public void setMitigationNotes(String mitigationNotes) {
        this.mitigationNotes = mitigationNotes;
    }



}
