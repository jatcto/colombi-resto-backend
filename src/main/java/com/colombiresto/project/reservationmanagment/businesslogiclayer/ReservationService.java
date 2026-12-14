package com.colombiresto.project.reservationmanagment.businesslogiclayer;

import com.colombiresto.project.reservationmanagment.domainlayer.Reservation;

import java.util.List;
import java.util.UUID;

public interface ReservationService {
    List<Reservation> getAllReservations();
    Reservation getReservationById(UUID reservationId);
    List<Reservation> getReservationsByCustomerId(UUID customerId);
    List<Reservation> getReservationsByRestaurantId(UUID restaurantId);
    Reservation createReservation(Reservation reservation);
    Reservation updateReservation(UUID reservationId, Reservation updated);
    Reservation confirmReservation(UUID reservationId);
    Reservation cancelReservation(UUID reservationId);
    void deleteReservation(UUID reservationId);
}