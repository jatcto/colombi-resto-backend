package com.colombiresto.project.reservationmanagment.domainlayer;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "reservations")
@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter(AccessLevel.NONE)
    private int id;

    @Embedded
    private ReservationId reservationId;

    @Embedded
    private CustomerId customerId;

    @Embedded
    private RestaurantId restaurantId;

    @Embedded
    private PartyDetails partyDetails;

    @Embedded
    private TimeSlot timeSlot;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ReservationStatus status;

    public Reservation(ReservationId reservationId, CustomerId customerId,
                       RestaurantId restaurantId, PartyDetails partyDetails,
                       TimeSlot timeSlot, ReservationStatus status) {
        if (reservationId == null || customerId == null || restaurantId == null
                || partyDetails == null || timeSlot == null || status == null) {
            throw new IllegalArgumentException("All reservation fields are required.");
        }
        this.reservationId = reservationId;
        this.customerId = customerId;
        this.restaurantId = restaurantId;
        this.partyDetails = partyDetails;
        this.timeSlot = timeSlot;
        this.status = status;
    }

    public Reservation(CustomerId customerId, RestaurantId restaurantId,
                       PartyDetails partyDetails, TimeSlot timeSlot) {
        this(ReservationId.generate(), customerId, restaurantId, partyDetails,
                timeSlot, ReservationStatus.PENDING);
    }

    public void confirm() {
        if (status != ReservationStatus.PENDING) {
            throw new IllegalStateException("Only a pending reservation can be confirmed.");
        }
        this.status = ReservationStatus.CONFIRMED;
    }

    public void cancel() {
        if (status == ReservationStatus.CANCELLED || status == ReservationStatus.COMPLETED) {
            throw new IllegalStateException("This reservation cannot be cancelled.");
        }
        this.status = ReservationStatus.CANCELLED;
    }

    public void update(CustomerId customerId, RestaurantId restaurantId,
                       PartyDetails partyDetails, TimeSlot timeSlot) {
        this.customerId = customerId;
        this.restaurantId = restaurantId;
        this.partyDetails = partyDetails;
        this.timeSlot = timeSlot;
    }
}