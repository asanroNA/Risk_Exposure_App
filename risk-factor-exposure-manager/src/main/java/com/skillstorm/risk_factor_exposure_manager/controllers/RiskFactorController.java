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

import com.skillstorm.risk_factor_exposure_manager.dto.request.RiskFactorRequestDTO;
import com.skillstorm.risk_factor_exposure_manager.dto.response.RiskFactorResponseDTO;
import com.skillstorm.risk_factor_exposure_manager.services.RiskFactorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/risk-factors")
@CrossOrigin(origins = "http://localhost:4200")
public class RiskFactorController {
    private final RiskFactorService service;

    public RiskFactorController(RiskFactorService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<RiskFactorResponseDTO>> getAllRiskFactors(){
        return new ResponseEntity<>(service.getAllRiskFactors(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RiskFactorResponseDTO> getRiskFactorById(@PathVariable int id){
        return new ResponseEntity<>(service.getRiskFactorById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<RiskFactorResponseDTO> createRiskFactor(@Valid @RequestBody RiskFactorRequestDTO requestDTO){
        return new ResponseEntity<>(service.createRiskFactor(requestDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RiskFactorResponseDTO> updateRiskFactor(@Valid @RequestBody RiskFactorRequestDTO requestDTO, 
                                                @PathVariable int id) {
        return new ResponseEntity<>(service.updateRiskFactor(id, requestDTO), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRiskFactor(@PathVariable int id) {
        service.deleteRiskFactor(id);
        return ResponseEntity.noContent().build();
    }

}
