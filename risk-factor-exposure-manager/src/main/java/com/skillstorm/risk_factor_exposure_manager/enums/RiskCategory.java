package com.skillstorm.risk_factor_exposure_manager.enums;

public enum RiskCategory {
    MARKET("market"),
    CREDIT("credit"),
    LIQUIDITY("liquidity"),
    OPERATIONAL("operational"),
    REGULATORY("regulatory");

    private final String dbValue;

    private RiskCategory(String dbValue) {
        this.dbValue = dbValue;
    }

    public String getDbValue() {
        return dbValue;
    }

    
}
