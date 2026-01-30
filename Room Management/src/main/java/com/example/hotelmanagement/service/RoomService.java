package com.example.hotelmanagement.service;

import com.example.hotelmanagement.dto.RoomRequestDTO;
import com.example.hotelmanagement.dto.RoomResponseDTO;
import com.example.hotelmanagement.entity.Room;
import com.example.hotelmanagement.entity.RoomType;
import com.example.hotelmanagement.enums.RoomStatus;
import com.example.hotelmanagement.repository.RoomRepository;
import com.example.hotelmanagement.repository.RoomTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;
    private final RoomTypeRepository roomTypeRepository;

    public RoomResponseDTO createRoom(RoomRequestDTO dto) {
        RoomType roomType = roomTypeRepository.findById(dto.roomTypeId())
                .orElseThrow(() -> new RuntimeException("Room type not found"));

        Room room = new Room();
        room.setRoomNumber(dto.roomNumber());
        room.setFloor(dto.floor());
        room.setStatus(dto.status());
        room.setViewType(dto.viewType());
        room.setIsSmoking(dto.isSmoking());
        room.setRoomType(roomType);

        Room savedRoom = roomRepository.save(room);
        return mapToDTO(savedRoom);
    }

    public List<RoomResponseDTO> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }



    public List<RoomResponseDTO> getAvailableRooms() {
        return roomRepository.findByStatus(RoomStatus.AVAILABLE)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }
    public RoomResponseDTO getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found with id " + id));

        return mapToDTO(room);
    }

    public RoomResponseDTO updateRoomStatus(Long id, RoomStatus status) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        room.setStatus(status);
        return mapToDTO(roomRepository.save(room));
    }

    public void deleteRoom(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found with id " + id));

        roomRepository.delete(room);
    }

    private RoomResponseDTO mapToDTO(Room room) {
        return new RoomResponseDTO(
                room.getId(),
                room.getRoomNumber(),
                room.getFloor(),
                room.getStatus(),
                room.getViewType(),
                room.getIsSmoking(),
                room.getRoomType().getName()
        );
    }
}
