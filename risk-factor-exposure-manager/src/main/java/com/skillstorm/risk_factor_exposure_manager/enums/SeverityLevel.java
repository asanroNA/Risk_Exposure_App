package com.skillstorm.risk_factor_exposure_manager.enums;

public enum SeverityLevel {
    LOW("low"),
    MEDIUM("medium"),
    HIGH("high"),
    CRITICAL("critical");

    private final String dbValue;

    private SeverityLevel(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }
    
}
