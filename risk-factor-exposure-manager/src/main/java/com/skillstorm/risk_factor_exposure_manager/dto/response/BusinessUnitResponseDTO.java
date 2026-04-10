package com.skillstorm.risk_factor_exposure_manager.dto.response;

import com.skillstorm.risk_factor_exposure_manager.enums.Division;
import com.skillstorm.risk_factor_exposure_manager.enums.Region;
import com.skillstorm.risk_factor_exposure_manager.enums.Status;
import com.skillstorm.risk_factor_exposure_manager.models.BusinessUnit;

public class BusinessUnitResponseDTO {
    private int id;
    private String name;
    private Division division;
    private Region region;
    private Status status;
    private int exposureCount;
    
    
    public BusinessUnitResponseDTO(){}


    public BusinessUnitResponseDTO(int id, String name, Division division, Region region, 
            Status status) {
        this.id = id;
        this.name = name;
        this.division = division;
        this.region = region;
        this.status = status;
    } 

    public BusinessUnitResponseDTO(int id, String name, Division division, Region region, 
            Status status, int exposureCount) {
        this.id = id;
        this.name = name;
        this.division = division;
        this.region = region;
        this.status = status;
        this.exposureCount = exposureCount;
    } 



    public static BusinessUnitResponseDTO from(BusinessUnit bu) {
        return new BusinessUnitResponseDTO(bu.getId(), bu.getName(), bu.getDivision(), bu.getRegion(), bu.getStatus());
    }

    public static BusinessUnitResponseDTO from(BusinessUnit bu, int exposureCount) {
        return new BusinessUnitResponseDTO(bu.getId(), bu.getName(), bu.getDivision(), bu.getRegion(), bu.getStatus(), exposureCount);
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

    public int getExposureCount() {
        return exposureCount;
    }

    public void setExposureCount(int exposureCount) {
        this.exposureCount = exposureCount;
    }

}
