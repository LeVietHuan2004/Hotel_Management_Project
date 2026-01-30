package com.example.hotelmanagement.controller;

import com.example.hotelmanagement.dto.RoomRequestDTO;
import com.example.hotelmanagement.dto.RoomResponseDTO;
import com.example.hotelmanagement.enums.RoomStatus;
import com.example.hotelmanagement.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @PostMapping
    public RoomResponseDTO createRoom(@Valid @RequestBody RoomRequestDTO dto) {
        return roomService.createRoom(dto);
    }

    @GetMapping
    public List<RoomResponseDTO> getAllRooms() {
        return roomService.getAllRooms();
    }

    @GetMapping("/available")
    public List<RoomResponseDTO> getAvailableRooms() {
        return roomService.getAvailableRooms();
    }

    @GetMapping("/{id}")
    public RoomResponseDTO getRoomById(@PathVariable Long id) {
        return roomService.getRoomById(id);
    }



    @PatchMapping("/{id}/status")
    public RoomResponseDTO updateRoomStatus(
            @PathVariable Long id,
            @RequestParam RoomStatus status) {
        return roomService.updateRoomStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
    }

}