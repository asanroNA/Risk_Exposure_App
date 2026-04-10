package com.skillstorm.risk_factor_exposure_manager.services;

import com.skillstorm.risk_factor_exposure_manager.repository.ExposureRepository;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import com.skillstorm.risk_factor_exposure_manager.dto.request.BusinessUnitRequestDTO;
import com.skillstorm.risk_factor_exposure_manager.dto.response.BusinessUnitResponseDTO;
import com.skillstorm.risk_factor_exposure_manager.enums.Status;
import com.skillstorm.risk_factor_exposure_manager.models.BusinessUnit;
import com.skillstorm.risk_factor_exposure_manager.repository.BusinessUnitRepository;




@Service
public class BusinessUnitService {

    private final ExposureRepository exposureRepository;
    private final BusinessUnitRepository repository;
    private static final Logger log = LoggerFactory.getLogger(BusinessUnitService.class);

    public BusinessUnitService(BusinessUnitRepository repository, ExposureRepository exposureRepository) {
        this.repository = repository;
        this.exposureRepository = exposureRepository;
    }

    public List<BusinessUnitResponseDTO> getAllBusinessUnits() {
        
        return repository.findAll().stream().map(bu -> {
            int exposureCount = exposureRepository.countActiveExposuresByBusinessUnitId(bu.getId());
           return BusinessUnitResponseDTO.from(bu, exposureCount);
        }).toList();
    }

    public BusinessUnitResponseDTO getBusinessUnitById(int id) {
        return BusinessUnitResponseDTO.from(findBusinessUnitById(id));
    }

    @Transactional
    public BusinessUnitResponseDTO createBusinessUnit(BusinessUnitRequestDTO requestDTO) {
        return BusinessUnitResponseDTO.from(repository.save(requestDTO.toEntity())); 
    }

    @Transactional
    public BusinessUnitResponseDTO updateBusinessUnit(int id, BusinessUnitRequestDTO requestDTO) {
        BusinessUnit bu = findBusinessUnitById(id);

        bu.setName(requestDTO.name());
        bu.setDivision(requestDTO.division());
        bu.setRegion(requestDTO.region());
        bu.setStatus(requestDTO.status());
      //  bu.setExposureCount();

        return BusinessUnitResponseDTO.from(repository.save(bu));
    }

    @Transactional
    public void deleteBusinessUnit(int id) {
        BusinessUnit bu = findBusinessUnitById(id);

        /** Soft Deletes all exposure records for this Unit */
        exposureRepository.findAllByBusinessUnitId(id).forEach(exposure -> exposure.setDeleted(true));

        bu.setStatus(Status.INACTIVE);
        bu.setDeleted(true); 
        repository.save(bu);
    }


    /**
     * findBusinessUnitById
     * 
     * Helper method, returns Business Unit record of given Id
     * 
     */
    public BusinessUnit findBusinessUnitById(int id) {
        BusinessUnit bu = repository.findById(id).orElseThrow(() -> {
            log.warn("Business Unit not found with id: {}", id);
            return new EntityNotFoundException("Business Unit not found with id: {}");
        });
        return bu;
    }

}
