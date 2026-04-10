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

import com.skillstorm.risk_factor_exposure_manager.dto.request.RiskFactorRequestDTO;
import com.skillstorm.risk_factor_exposure_manager.dto.response.RiskFactorResponseDTO;
import com.skillstorm.risk_factor_exposure_manager.enums.RiskCategory;
import com.skillstorm.risk_factor_exposure_manager.enums.SeverityLevel;
import com.skillstorm.risk_factor_exposure_manager.models.RiskFactor;
import com.skillstorm.risk_factor_exposure_manager.repository.ExposureRepository;
import com.skillstorm.risk_factor_exposure_manager.repository.RiskFactorRepository;
import com.skillstorm.risk_factor_exposure_manager.services.RiskFactorService;

import jakarta.persistence.EntityNotFoundException;

@ExtendWith(MockitoExtension.class)
public class RiskFactorServiceTest {

    @Mock
    private RiskFactorRepository repository;

    @Mock
    private ExposureRepository exposureRepository;

    @InjectMocks
    private RiskFactorService service;

    private RiskFactor sampleRiskFactor;
    private RiskFactorRequestDTO sampleRequest;

    @BeforeEach
    void setUp() {
        sampleRiskFactor = new RiskFactor(
            1, "Market Volatility", RiskCategory.MARKET, SeverityLevel.HIGH,
            "Risk due to market fluctuations", List.of()
        );
        sampleRequest = new RiskFactorRequestDTO(
            "Market Volatility", RiskCategory.MARKET, SeverityLevel.HIGH,
            "Risk due to market fluctuations"
        );
    }


    @Test
    void getAllRiskFactors_returnsListOfDTOs() {
        when(repository.findAll()).thenReturn(List.of(sampleRiskFactor));

        List<RiskFactorResponseDTO> result = service.getAllRiskFactors();

        assertEquals(1, result.size());
        assertEquals("Market Volatility", result.get(0).getName());
        assertEquals(RiskCategory.MARKET, result.get(0).getRiskCategory());
    }

    @Test
    void getAllRiskFactors_returnsEmptyList_whenNoneExist() {
        when(repository.findAll()).thenReturn(List.of());

        List<RiskFactorResponseDTO> result = service.getAllRiskFactors();

        assertTrue(result.isEmpty());
    }

    @Test
    void getRiskFactorById_returnsDTO_whenFound() {
        when(repository.findById(1)).thenReturn(Optional.of(sampleRiskFactor));

        RiskFactorResponseDTO result = service.getRiskFactorById(1);

        assertEquals("Market Volatility", result.getName());
        assertEquals(SeverityLevel.HIGH, result.getSeverityLevel());
    }

    @Test
    void getRiskFactorById_throwsEntityNotFoundException_whenNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.getRiskFactorById(99));
    }


    @Test
    void createRiskFactor_savesAndReturnsDTO() {
        when(repository.save(any(RiskFactor.class))).thenReturn(sampleRiskFactor);

        RiskFactorResponseDTO result = service.createRiskFactor(sampleRequest);

        assertNotNull(result);
        assertEquals("Market Volatility", result.getName());
        verify(repository, times(1)).save(any(RiskFactor.class));
    }

    @Test
    void updateRiskFactor_updatesFieldsAndReturnsDTO() {
        RiskFactorRequestDTO updateRequest = new RiskFactorRequestDTO(
            "Updated Risk", RiskCategory.CREDIT, SeverityLevel.CRITICAL,
            "Updated description"
        );
        RiskFactor updatedRiskFactor = new RiskFactor(
            1, "Updated Risk", RiskCategory.CREDIT, SeverityLevel.CRITICAL,
            "Updated description", List.of()
        );

        when(repository.findById(1)).thenReturn(Optional.of(sampleRiskFactor));
        when(repository.save(any(RiskFactor.class))).thenReturn(updatedRiskFactor);

        RiskFactorResponseDTO result = service.updateRiskFactor(1, updateRequest);

        assertEquals("Updated Risk", result.getName());
        assertEquals(RiskCategory.CREDIT, result.getRiskCategory());
        assertEquals(SeverityLevel.CRITICAL, result.getSeverityLevel());
        verify(repository, times(1)).save(any(RiskFactor.class));
    }

    @Test
    void updateRiskFactor_throwsEntityNotFoundException_whenNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () ->
            service.updateRiskFactor(99, sampleRequest));
    }

    @Test
    void deleteRiskFactor_softDeletesRiskFactor() {
        when(repository.findById(1)).thenReturn(Optional.of(sampleRiskFactor));
        when(exposureRepository.findAllByRiskFactorId(1)).thenReturn(List.of());

        service.deleteRiskFactor(1);

        assertTrue(sampleRiskFactor.getDeleted());
        verify(repository, times(1)).save(sampleRiskFactor);
    }

    @Test
    void deleteRiskFactor_throwsEntityNotFoundException_whenNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.deleteRiskFactor(99));
    }



    @Test
    void findRiskFactorById_returnsEntity_whenFound() {
        when(repository.findById(1)).thenReturn(Optional.of(sampleRiskFactor));

        RiskFactor result = service.findRiskFactorById(1);

        assertEquals(1, result.getId());
        assertEquals("Market Volatility", result.getName());
    }

    @Test
    void findRiskFactorById_throwsEntityNotFoundException_whenNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> service.findRiskFactorById(99));
    }
}