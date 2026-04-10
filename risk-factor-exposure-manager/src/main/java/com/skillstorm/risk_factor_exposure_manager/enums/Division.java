package com.skillstorm.risk_factor_exposure_manager.enums;

public enum Division {
    RETAIL_BANKING("retail_banking"),
    INVESTMENT_BANKING("investment_banking"),
    WEALTH_MANAGEMENT("wealth_management"),
    TREASURY("treasury");

    private final String dbValue;

    Division(String dbValue) {
        this.dbValue = dbValue;
    }
    public String getDbValue(){
        return dbValue;
    }
}


