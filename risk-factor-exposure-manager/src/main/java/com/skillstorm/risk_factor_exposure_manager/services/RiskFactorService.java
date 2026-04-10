package com.skillstorm.risk_factor_exposure_manager.services;


import com.skillstorm.risk_factor_exposure_manager.repository.ExposureRepository;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.skillstorm.risk_factor_exposure_manager.dto.request.RiskFactorRequestDTO;
import com.skillstorm.risk_factor_exposure_manager.dto.response.RiskFactorResponseDTO;
import com.skillstorm.risk_factor_exposure_manager.models.RiskFactor;
import com.skillstorm.risk_factor_exposure_manager.repository.RiskFactorRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;


@Service
public class RiskFactorService {

    private final ExposureRepository exposureRepository;
    private final RiskFactorRepository repository;
    private static final Logger log = LoggerFactory.getLogger(RiskFactorService.class);
    
    public RiskFactorService(RiskFactorRepository repository, ExposureRepository exposureRepository) {
        this.repository = repository;
        this.exposureRepository = exposureRepository;
    }

    public List<RiskFactorResponseDTO> getAllRiskFactors() {
        return repository.findAll().stream().map(RiskFactorResponseDTO::from).toList();
    }

    public RiskFactorResponseDTO getRiskFactorById(int id){
        return RiskFactorResponseDTO.from(findRiskFactorById(id));
    }

    @Transactional
    public RiskFactorResponseDTO createRiskFactor(RiskFactorRequestDTO requestDTO) {
        return RiskFactorResponseDTO.from(repository.save(requestDTO.toEntity()));
    }

    @Transactional
    public RiskFactorResponseDTO updateRiskFactor(int id, RiskFactorRequestDTO requestDTO) {
        RiskFactor rf = findRiskFactorById(id);

        rf.setName(requestDTO.name());
        rf.setRiskCategory(requestDTO.riskCategory());
        rf.setSeverityLevel(requestDTO.severityLevel());
        rf.setDescription(requestDTO.description());

        return RiskFactorResponseDTO.from(repository.save(rf));
    }

    @Transactional
    public void deleteRiskFactor(int id) {
        RiskFactor rf = findRiskFactorById(id);

        /** Soft Deletes all exposure records for this risk factor */
        exposureRepository.findAllByRiskFactorId(id).forEach(exposure -> exposure.setDeleted(true));

        rf.setDeleted(true);
        repository.save(rf);
    }


    /**
     * findRiskFactorById
     * 
     * Helper method, returns Risk Factor record of given Id
     * 
     */
    public RiskFactor findRiskFactorById(int id){
        RiskFactor rf = repository.findById(id).orElseThrow( () -> {
            log.warn("Risk Factor not found with id: {}", id);
            return new EntityNotFoundException("Risk Factor not found with id: " + id);
        });
        return rf;
    }


    
}
