package com.skillstorm.risk_factor_exposure_manager.enums;

public enum Status {
    ACTIVE("active"),
    INACTIVE("inactive");

    private final String dbValue;

    Status(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }
}
