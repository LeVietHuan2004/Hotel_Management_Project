package com.example.hotelmanagement.controller;

import com.example.hotelmanagement.dto.FacilityResponseDTO;
import com.example.hotelmanagement.service.FacilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms/{roomId}/facilities")
@RequiredArgsConstructor
public class RoomFacilityController {

    private final FacilityService facilityService;

    @PostMapping("/{facilityId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void assign(@PathVariable Long roomId, @PathVariable Long facilityId) {
        facilityService.assignFacilityToRoom(roomId, facilityId);
    }

    @DeleteMapping("/{facilityId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable Long roomId, @PathVariable Long facilityId) {
        facilityService.removeFacilityFromRoom(roomId, facilityId);
    }

    @GetMapping
    public List<FacilityResponseDTO> list(@PathVariable Long roomId) {
        return facilityService.getFacilitiesByRoom(roomId);
    }
}
