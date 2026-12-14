package com.colombiresto.project.reservationmanagment.repositorylayer;

import com.colombiresto.project.reservationmanagment.domainlayer.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    Optional<Reservation> findByReservationIdValue(UUID value);
    boolean existsByReservationIdValue(UUID value);
    List<Reservation> findAllByCustomerIdValue(UUID customerId);
    List<Reservation> findAllByRestaurantIdValue(UUID restaurantId);
}