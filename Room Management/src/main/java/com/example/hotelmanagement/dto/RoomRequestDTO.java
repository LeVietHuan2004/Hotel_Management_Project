package com.example.hotelmanagement.dto;

import com.example.hotelmanagement.enums.RoomStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RoomRequestDTO(
        @NotBlank String roomNumber,
        Integer floor,
        RoomStatus status,
        String viewType,
        Boolean isSmoking,
        @NotNull Long roomTypeId
) {}