package com.skillstorm.risk_factor_exposure_manager.enums;

public enum ExposureLevel {
    LOW("low"),
    MEDIUM("medium"),
    HIGH("high");

    private final String dbValue;

    private ExposureLevel(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }
    
}
