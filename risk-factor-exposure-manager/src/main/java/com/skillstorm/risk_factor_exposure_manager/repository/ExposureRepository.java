package com.skillstorm.risk_factor_exposure_manager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.skillstorm.risk_factor_exposure_manager.models.Exposure;



@Repository
public interface ExposureRepository extends JpaRepository<Exposure, Integer>{

    // Used for soft-deleting records, JPA automatically looks at the id
    // of the BusinessUnit/RiskFactor object
    List<Exposure> findAllByBusinessUnitId(Integer businessUnitId);
    List<Exposure> findAllByRiskFactorId(Integer riskFactorId);

    @Query("SELECT COUNT(e) FROM Exposure e WHERE e.businessUnit.id = :id")
    int countActiveExposuresByBusinessUnitId(@Param("id") Integer id);
    // List<>
}
