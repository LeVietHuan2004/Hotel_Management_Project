package com.example.hotelmanagement.repository;

import com.example.hotelmanagement.entity.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomTypeRepository extends JpaRepository<RoomType, Long> {
}