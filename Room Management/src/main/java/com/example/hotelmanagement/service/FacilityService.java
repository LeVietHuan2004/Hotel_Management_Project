package com.example.hotelmanagement.service;

import com.example.hotelmanagement.dto.FacilityCreateRequest;
import com.example.hotelmanagement.dto.FacilityResponseDTO;
import com.example.hotelmanagement.entity.Facility;
import com.example.hotelmanagement.entity.Room;
import com.example.hotelmanagement.repository.FacilityRepository;
import com.example.hotelmanagement.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FacilityService {

    private final FacilityRepository facilityRepository;
    private final RoomRepository roomRepository;

    public FacilityResponseDTO createFacility(FacilityCreateRequest request) {
        Facility facility = new Facility();
        facility.setName(request.name());
        facility.setDescription(request.description());
        Facility saved = facilityRepository.save(facility);
        return mapToDTO(saved);
    }

    public List<FacilityResponseDTO> getAllFacilities() {
        return facilityRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public FacilityResponseDTO getFacilityById(Long id) {
        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Facility not found"));
        return mapToDTO(facility);
    }

    @Transactional
    public void assignFacilityToRoom(Long roomId, Long facilityId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        Facility facility = facilityRepository.findById(facilityId)
                .orElseThrow(() -> new RuntimeException("Facility not found"));
        room.getFacilities().add(facility);
    }

    @Transactional
    public void removeFacilityFromRoom(Long roomId, Long facilityId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        Facility facility = facilityRepository.findById(facilityId)
                .orElseThrow(() -> new RuntimeException("Facility not found"));
        room.getFacilities().remove(facility);
    }

    @Transactional(readOnly = true)
    public List<FacilityResponseDTO> getFacilitiesByRoom(Long roomId) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        return room.getFacilities().stream()
                .map(this::mapToDTO)
                .toList();
    }

    private FacilityResponseDTO mapToDTO(Facility facility) {
        return new FacilityResponseDTO(
                facility.getId(),
                facility.getName(),
                facility.getDescription());
    }
}
