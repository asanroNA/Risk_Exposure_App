package com.skillstorm.risk_factor_exposure_manager.services;


import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.skillstorm.risk_factor_exposure_manager.dto.request.ExposureRequestDTO;
import com.skillstorm.risk_factor_exposure_manager.dto.response.ExposureResponseDTO;
import com.skillstorm.risk_factor_exposure_manager.enums.MitigationStatus;
import com.skillstorm.risk_factor_exposure_manager.enums.Status;
import com.skillstorm.risk_factor_exposure_manager.models.BusinessUnit;
import com.skillstorm.risk_factor_exposure_manager.models.Exposure;
import com.skillstorm.risk_factor_exposure_manager.models.RiskFactor;
import com.skillstorm.risk_factor_exposure_manager.repository.BusinessUnitRepository;
import com.skillstorm.risk_factor_exposure_manager.repository.ExposureRepository;
import com.skillstorm.risk_factor_exposure_manager.repository.RiskFactorRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class ExposureService {
    
    // Injecting repositories
    private final ExposureRepository repository;
    private final BusinessUnitRepository businessUnitRepository;
    private final RiskFactorRepository riskFactorRepository;

    private static final Logger log = LoggerFactory.getLogger(Exposure.class);

    public ExposureService(ExposureRepository repository, BusinessUnitRepository businessUnitRepository,
            RiskFactorRepository riskFactorRepository) {
        this.repository = repository;
        this.businessUnitRepository = businessUnitRepository;
        this.riskFactorRepository = riskFactorRepository;
    }
   
    public List<ExposureResponseDTO> getAllExposures() {
        return repository.findAll().stream().map(ExposureResponseDTO::from).toList();
    }

    public List<ExposureResponseDTO> getAllExposuresByBusinessUnitId(int id){
        return repository.findAllByBusinessUnitId(id).stream().map(ExposureResponseDTO::from).toList();
    }

    public List<ExposureResponseDTO> getAllExposuresByRiskFactorId(int id) {
        return repository.findAllByRiskFactorId(id).stream().map(ExposureResponseDTO::from).toList();
    }

    public ExposureResponseDTO getExposureById(int id){
        return ExposureResponseDTO.from(findExposureById(id));
    }

    @Transactional
    public ExposureResponseDTO createExposure(ExposureRequestDTO requestDTO){
        Exposure exposure = buildExposureFromDTO(requestDTO);
        return ExposureResponseDTO.from(repository.save(exposure));
    }

    @Transactional
    public ExposureResponseDTO updateExposure(int id, ExposureRequestDTO requestDTO) {
        Exposure exposure = findExposureById(id);

        // Update only these fields
        exposure.setExposureLevel(requestDTO.exposureLevel());
        exposure.setAssessmentDate(requestDTO.assessmentDate());
        exposure.setMitigationStatus(requestDTO.mitigationStatus());
        exposure.setMitigationNotes(requestDTO.mitigationNotes());

        return ExposureResponseDTO.from(repository.save(exposure));
    }

    @Transactional
    public void deleteExposure(int id){
        Exposure exposure = findExposureById(id);

        exposure.setDeleted(true);
        repository.save(exposure);
    }


    /**
     * findExposureById
     * 
     * Helper method, returns Exposure record of given Id
     * 
     */
    public Exposure findExposureById(int id){
        Exposure exposure = repository.findById(id).orElseThrow(() -> {
            log.warn("Exposure not found with id: {}");
            return new EntityNotFoundException("Exposure not found with id: "+ id);
        });
        return exposure;
    }

    /**
     * buildExposureFromDTO
     * 
     * helper method, used to create Exposure object from a request dto
     */
    public Exposure buildExposureFromDTO(ExposureRequestDTO requestDTO) {
        /**
         * Have to get the Business Unit and Risk Factor object before creating Exposure.
         */
        BusinessUnit bu = businessUnitRepository.findById(requestDTO.businessUnitId())
                    .orElseThrow(() -> new EntityNotFoundException("Business Unit not found with id:" + requestDTO.businessUnitId()
                ));
        RiskFactor rf = riskFactorRepository.findById(requestDTO.riskFactorId())
                    .orElseThrow(() -> new EntityNotFoundException("Risk Factor not found with id" + requestDTO.riskFactorId())
                );
        
        // edge case - when BusinessFactor.Status == INACTIVE
        if (bu.getStatus() == Status.INACTIVE){
            throw new IllegalStateException("Cannot create exposure for inactive Business Unit: " + bu.getName());
        }
        
        Exposure exposure = new Exposure();
        exposure.setBusinessUnit(bu);
        exposure.setRiskFactor(rf);
        exposure.setExposureLevel(requestDTO.exposureLevel());
        exposure.setAssessmentDate(requestDTO.assessmentDate());
        exposure.setMitigationStatus(
            requestDTO.mitigationStatus() != null ? requestDTO.mitigationStatus() : MitigationStatus.NOT_STARTED
        );
        exposure.setMitigationNotes(requestDTO.mitigationNotes());

        return exposure;
    }
    
}
