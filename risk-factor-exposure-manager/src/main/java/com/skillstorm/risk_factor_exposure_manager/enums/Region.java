package com.skillstorm.risk_factor_exposure_manager.enums;

public enum Region {
    NORTH_AMERICA("north_america"),
    EMEA("emea"),
    APAC("apac");

    private final String dbValue;

    Region(String dbValue){
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }
    
}
