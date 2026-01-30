package com.example.hotelmanagement.repository;

import com.example.hotelmanagement.entity.Facility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacilityRepository extends JpaRepository<Facility, Long> {
}
