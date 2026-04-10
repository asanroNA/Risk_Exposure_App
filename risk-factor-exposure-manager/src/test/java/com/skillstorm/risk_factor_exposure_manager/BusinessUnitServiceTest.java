package com.skillstorm.risk_factor_exposure_manager;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.skillstorm.risk_factor_exposure_manager.dto.request.BusinessUnitRequestDTO;
import com.skillstorm.risk_factor_exposure_manager.dto.response.BusinessUnitResponseDTO;
import com.skillstorm.risk_factor_exposure_manager.enums.Division;
import com.skillstorm.risk_factor_exposure_manager.enums.Region;
import com.skillstorm.risk_factor_exposure_manager.enums.Status;
import com.skillstorm.risk_factor_exposure_manager.models.BusinessUnit;
import com.skillstorm.risk_factor_exposure_manager.repository.BusinessUnitRepository;
import com.skillstorm.risk_factor_exposure_manager.repository.ExposureRepository;
import com.skillstorm.risk_factor_exposure_manager.services.BusinessUnitService;

import jakarta.persistence.EntityNotFoundException;

@ExtendWith(MockitoExtension.class)
public class BusinessUnitServiceTest {

    @Mock
    private BusinessUnitRepository repository;

    @Mock
    private ExposureRepository exposureRepository;

    @InjectMocks
    private BusinessUnitService service;

    private BusinessUnit sampleUnit;
    private BusinessUnitRequestDTO sampleRequest;

    @BeforeEach
    void setUp() {
        sampleUnit = new BusinessUnit(1, "Wealth Management", Division.WEALTH_MANAGEMENT, Region.EMEA, Status.ACTIVE);
        sampleRequest = new BusinessUnitRequestDTO("Wealth Management", Division.WEALTH_MANAGEMENT, Region.EMEA, Status.ACTIVE);
    }


    @Test
    void getAllBusinessUnits_returnsListOfDTOs() {
        when(repository.findAll()).thenReturn(List.of(sampleUnit));
        when(exposureRepository.countActiveExposuresByBusinessUnitId(1)).thenReturn(3);

        List<BusinessUnitResponseDTO> result = service.getAllBusinessUnits();

        assertEquals(1, result.size());
        assertEquals("Wealth Management", result.get(0).getName());
        assertEquals(3, result.get(0).getExposureCount());
    }

    @Test
    void getAllBusinessUnits_returnsEmptyList_whenNoneExist() {
        when(repository.findAll()).thenReturn(List.of());

        List<BusinessUnitResponseDTO> result = service.getAllBusinessUnits();

        assertTrue(result.isEmpty());
    }


    @Test
    void getBusinessUnitById_returnsDTO_whenFound() {
        when(repository.findById(1)).thenReturn(Optional.of(sampleUnit));

        BusinessUnitResponseDTO result = service.getBusinessUnitById(1);

        assertEquals("Wealth Management", result.getName());
        assertEquals(Division.WEALTH_MANAGEMENT, result.getDivision());
    }

    @Test
    void getBusinessUnitById_throwsEntityNotFoundException_whenNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getBusinessUnitById(99));
    }

    @Test
    void createBusinessUnit_savesAndReturnsDTO() {
        when(repository.save(any(BusinessUnit.class))).thenReturn(sampleUnit);

        BusinessUnitResponseDTO result = service.createBusinessUnit(sampleRequest);

        assertNotNull(result);
        assertEquals("Wealth Management", result.getName());
        verify(repository, times(1)).save(any(BusinessUnit.class));
    }


    @Test
    void updateBusinessUnit_updatesFieldsAndReturnsDTO() {
        BusinessUnitRequestDTO updateRequest = new BusinessUnitRequestDTO(
            "Updated Name", Division.WEALTH_MANAGEMENT, Region.EMEA, Status.ACTIVE
        );
        BusinessUnit updatedUnit = new BusinessUnit(1, "Updated Name", Division.WEALTH_MANAGEMENT, Region.EMEA, Status.ACTIVE);

        when(repository.findById(1)).thenReturn(Optional.of(sampleUnit));
        when(repository.save(any(BusinessUnit.class))).thenReturn(updatedUnit);

        BusinessUnitResponseDTO result = service.updateBusinessUnit(1, updateRequest);

        assertEquals("Updated Name", result.getName());
        verify(repository, times(1)).save(any(BusinessUnit.class));
    }

    @Test
    void updateBusinessUnit_throwsEntityNotFoundException_whenNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () ->
            service.updateBusinessUnit(99, sampleRequest));
    }



    @Test
    void deleteBusinessUnit_softDeletesAndSetsInactive() {
        when(repository.findById(1)).thenReturn(Optional.of(sampleUnit));
        when(exposureRepository.findAllByBusinessUnitId(1)).thenReturn(List.of());

        service.deleteBusinessUnit(1);

        assertTrue(sampleUnit.getDeleted());
        assertEquals(Status.INACTIVE, sampleUnit.getStatus());
        verify(repository, times(1)).save(sampleUnit);
    }

    @Test
    void deleteBusinessUnit_throwsEntityNotFoundException_whenNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.deleteBusinessUnit(99));
    }
    @Test
    void findBusinessUnitById_returnsEntity_whenFound() {
        when(repository.findById(1)).thenReturn(Optional.of(sampleUnit));

        BusinessUnit result = service.findBusinessUnitById(1);

        assertEquals(1, result.getId());
        assertEquals("Wealth Management", result.getName());
    }

    @Test
    void findBusinessUnitById_throwsEntityNotFoundException_whenNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.findBusinessUnitById(99));
    }
}
