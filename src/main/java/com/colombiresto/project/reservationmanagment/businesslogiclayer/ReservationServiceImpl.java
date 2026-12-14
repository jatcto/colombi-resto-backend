package com.colombiresto.project.reservationmanagment.businesslogiclayer;

import com.colombiresto.project.customermanagment.businesslogiclayer.CustomerService;
import com.colombiresto.project.exception.ResourceNotFoundException;
import com.colombiresto.project.reservationmanagment.domainlayer.Reservation;
import com.colombiresto.project.reservationmanagment.repositorylayer.ReservationRepository;
import com.colombiresto.project.restaurantmanagment.businesslogiclayer.RestaurantService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository reservationRepository;
    private final CustomerService customerService;
    private final RestaurantService restaurantService;

    public ReservationServiceImpl(ReservationRepository reservationRepository,
                                  CustomerService customerService,
                                  RestaurantService restaurantService) {
        this.reservationRepository = reservationRepository;
        this.customerService = customerService;
        this.restaurantService = restaurantService;
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation getReservationById(UUID reservationId) {
        return reservationRepository.findByReservationIdValue(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Reservation " + reservationId + " not found"));
    }

    @Override
    public List<Reservation> getReservationsByCustomerId(UUID customerId) {
        return reservationRepository.findAllByCustomerIdValue(customerId);
    }

    @Override
    public List<Reservation> getReservationsByRestaurantId(UUID restaurantId) {
        return reservationRepository.findAllByRestaurantIdValue(restaurantId);
    }

    @Override
    public Reservation createReservation(Reservation reservation) {
        checkReferences(reservation);
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(UUID reservationId, Reservation updated) {
        Reservation existing = getReservationById(reservationId);
        checkReferences(updated);
        existing.update(updated.getCustomerId(), updated.getRestaurantId(),
                updated.getPartyDetails(), updated.getTimeSlot());
        return reservationRepository.save(existing);
    }

    @Override
    public Reservation confirmReservation(UUID reservationId) {
        Reservation existing = getReservationById(reservationId);
        existing.confirm();
        return reservationRepository.save(existing);
    }

    @Override
    public Reservation cancelReservation(UUID reservationId) {
        Reservation existing = getReservationById(reservationId);
        existing.cancel();
        return reservationRepository.save(existing);
    }

    @Override
    public void deleteReservation(UUID reservationId) {
        reservationRepository.delete(getReservationById(reservationId));
    }

    private void checkReferences(Reservation reservation) {
        customerService.getCustomerById(reservation.getCustomerId().getValue());
        restaurantService.getRestaurantById(reservation.getRestaurantId().getValue());
    }
}