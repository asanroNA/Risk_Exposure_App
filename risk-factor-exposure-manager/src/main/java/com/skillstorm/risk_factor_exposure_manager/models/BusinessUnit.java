package com.skillstorm.risk_factor_exposure_manager.models;


import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.SQLRestriction;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.skillstorm.risk_factor_exposure_manager.enums.Division;
import com.skillstorm.risk_factor_exposure_manager.enums.Region;
import com.skillstorm.risk_factor_exposure_manager.enums.Status;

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

@Entity
@Table(name = "business_unit")
@SQLRestriction("deleted = false")
public class BusinessUnit {

    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String name;

    @Column
    @Enumerated(EnumType.STRING)
    private Division division;

    @Column
    @Enumerated(EnumType.STRING)
    private Region region;

    @Column
    @Enumerated(EnumType.STRING)
    private Status status = Status.ACTIVE;

    @Column
    private Boolean deleted = false;

    
    @JsonIgnore
    @OneToMany(targetEntity = Exposure.class, mappedBy = "businessUnit")
    List<Exposure> exposures = new ArrayList<>();

    /**
     *  Contructors
     * 
     * 
    */
    public BusinessUnit(){}

    public BusinessUnit(@NotBlank String name, @NotBlank Division division, @NotBlank Region region,
            @NotBlank Status status) {
        this.name = name;
        this.division = division;
        this.region = region;
        this.status = status;
    }
   
    public BusinessUnit(int id, @NotBlank String name, @NotBlank Division division, @NotBlank Region region,
            @NotBlank Status status) {
        this.id = id;
        this.name = name;
        this.division = division;
        this.region = region;
        this.status = status;
    }

    
    /** Setters & Getters */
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

    public Division getDivision() {
        return division;
    }

    public void setDivision(Division division) {
        this.division = division;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public Status getStatus() {
        return status;
    }

    
    public void setStatus(Status status) {
        this.status = status;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }


    @Override
    public String toString() {
        return "BusinessUnit [id=" + id + ", name=" + name + ", division=" + division + ", region=" + region
                + ", status=" + status + ", exposures=" + exposures + "]";
    }


}
