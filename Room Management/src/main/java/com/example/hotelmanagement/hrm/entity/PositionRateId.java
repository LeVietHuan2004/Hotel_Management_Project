package com.example.hotelmanagement.hrm.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class PositionRateId implements Serializable {

    @Column(name = "position_id")
    private Long positionId;

    @Column(name = "rate_id")
    private Long rateId;
}
