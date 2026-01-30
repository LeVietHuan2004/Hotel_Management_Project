package com.example.hotelmanagement.dto;

import jakarta.validation.constraints.NotBlank;

public record FacilityCreateRequest(
        @NotBlank String name,
        String description) {
}
