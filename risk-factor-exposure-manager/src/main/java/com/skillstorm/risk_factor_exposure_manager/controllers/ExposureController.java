package com.skillstorm.risk_factor_exposure_manager.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.risk_factor_exposure_manager.dto.request.ExposureRequestDTO;
import com.skillstorm.risk_factor_exposure_manager.dto.response.ExposureResponseDTO;
import com.skillstorm.risk_factor_exposure_manager.services.ExposureService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/exposures")
@CrossOrigin(origins = "http://localhost:4200")
public class ExposureController {

    public final ExposureService service;

    public ExposureController(ExposureService service) {
        this.service = service;
    }
    
    // GET all exposures for a specific business unit
    @GetMapping("/business-unit/{id}")
    public ResponseEntity<List<ExposureResponseDTO>> getAllExposuresByBusinessUnitId(@PathVariable int id) {
        return ResponseEntity.ok(service.getAllExposuresByBusinessUnitId(id));
    }

    // GET all exposures for a specific risk factor
    @GetMapping("/risk-factor/{id}")
    public ResponseEntity<List<ExposureResponseDTO>> getAllExposuresByRiskFactorId(@PathVariable int id) {
        return ResponseEntity.ok(service.getAllExposuresByRiskFactorId(id));
    }

    @GetMapping
    public ResponseEntity<List<ExposureResponseDTO>> getAllExposures() {
        return new ResponseEntity<>(service.getAllExposures(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExposureResponseDTO> getExposureById(@PathVariable int id) {
        return new ResponseEntity<>(service.getExposureById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ExposureResponseDTO> createExposure(@Valid @RequestBody ExposureRequestDTO requestDTO) {
        return new ResponseEntity<>(service.createExposure(requestDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExposureResponseDTO> updateExposure(@PathVariable int id, 
                                    @Valid @RequestBody ExposureRequestDTO requestDTO){
        return new ResponseEntity<>(service.updateExposure(id, requestDTO), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExposure(@PathVariable int id) {
        service.deleteExposure(id);
        return ResponseEntity.noContent().build();
    }


}
