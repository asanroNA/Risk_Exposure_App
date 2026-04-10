package com.skillstorm.risk_factor_exposure_manager.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillstorm.risk_factor_exposure_manager.dto.request.BusinessUnitRequestDTO;
import com.skillstorm.risk_factor_exposure_manager.dto.response.BusinessUnitResponseDTO;
import com.skillstorm.risk_factor_exposure_manager.services.BusinessUnitService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/business-units")
@CrossOrigin(origins = "http://localhost:4200")
public class BusinessUnitController {
    
    private final BusinessUnitService service;

    
    public BusinessUnitController(BusinessUnitService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<BusinessUnitResponseDTO>> getAllBusinessUnits() {
        
        // returns [] if empty
        List<BusinessUnitResponseDTO> businessUnits = service.getAllBusinessUnits();
        return new ResponseEntity<>(businessUnits, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BusinessUnitResponseDTO> getBusinessUnitById(@PathVariable int id){
        return new ResponseEntity<>(service.getBusinessUnitById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<BusinessUnitResponseDTO> createBusinessUnit(@Valid @RequestBody BusinessUnitRequestDTO requestDTO) {
        return new ResponseEntity<>(service.createBusinessUnit(requestDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BusinessUnitResponseDTO> updateBusinessUnit(@Valid @RequestBody BusinessUnitRequestDTO requestDTO,
                                                 @PathVariable int id) 
    {
        return new ResponseEntity<>(service.updateBusinessUnit(id, requestDTO), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBusinessUnit(@PathVariable int id) {
        service.deleteBusinessUnit(id);
        return ResponseEntity.noContent().build(); 
    }


    
}
