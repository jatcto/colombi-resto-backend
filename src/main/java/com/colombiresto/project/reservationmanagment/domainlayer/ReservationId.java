package com.colombiresto.project.reservationmanagment.domainlayer;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.UUID;

@Embeddable
@Getter
@ToString
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
public class ReservationId {

    @Column(name = "reservation_id", unique = true, nullable = false, updatable = false)
    private final UUID value;

    public ReservationId(UUID value) {
        if (value == null) {
            throw new IllegalArgumentException("Reservation id is required.");
        }
        this.value = value;
    }

    public static ReservationId generate() {
        return new ReservationId(UUID.randomUUID());
    }
}