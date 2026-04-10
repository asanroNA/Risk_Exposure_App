package com.skillstorm.risk_factor_exposure_manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillstorm.risk_factor_exposure_manager.models.RiskFactor;

@Repository
public interface RiskFactorRepository extends JpaRepository<RiskFactor, Integer> {

}
