package com.example.hotelmanagement.dto;

import com.example.hotelmanagement.enums.RoomStatus;

public record RoomResponseDTO(
        Long id,
        String roomNumber,
        Integer floor,
        RoomStatus status,
        String viewType,
        Boolean isSmoking,
        String roomTypeName
) {}
