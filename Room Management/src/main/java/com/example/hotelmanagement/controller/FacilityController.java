package com.example.hotelmanagement.controller;

import com.example.hotelmanagement.dto.FacilityCreateRequest;
import com.example.hotelmanagement.dto.FacilityResponseDTO;
import com.example.hotelmanagement.service.FacilityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/facilities")
@RequiredArgsConstructor
public class FacilityController {

    private final FacilityService facilityService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FacilityResponseDTO create(@Valid @RequestBody FacilityCreateRequest request) {
        return facilityService.createFacility(request);
    }

    @GetMapping
    public List<FacilityResponseDTO> getAll() {
        return facilityService.getAllFacilities();
    }

    @GetMapping("/{id}")
    public FacilityResponseDTO getById(@PathVariable Long id) {
        return facilityService.getFacilityById(id);
    }
}
