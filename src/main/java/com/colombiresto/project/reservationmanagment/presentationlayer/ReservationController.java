package com.colombiresto.project.reservationmanagment.presentationlayer;

import com.colombiresto.project.reservationmanagment.businesslogiclayer.ReservationDataMapper;
import com.colombiresto.project.reservationmanagment.businesslogiclayer.ReservationService;
import com.colombiresto.project.reservationmanagment.domainlayer.Reservation;
import com.colombiresto.project.reservationmanagment.presentationlayer.dto.ReservationRequestDTO;
import com.colombiresto.project.reservationmanagment.presentationlayer.dto.ReservationResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {

    private final ReservationService reservationService;
    private final ReservationDataMapper mapper;

    public ReservationController(ReservationService reservationService,
                                 ReservationDataMapper mapper) {
        this.reservationService = reservationService;
        this.mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<List<ReservationResponseDTO>> getAll() {
        return ResponseEntity.ok(
                mapper.entityListToResponseDTOList(reservationService.getAllReservations()));
    }

    @GetMapping("/{reservationId}")
    public ResponseEntity<ReservationResponseDTO> getById(@PathVariable UUID reservationId) {
        return ResponseEntity.ok(
                mapper.entityToResponseDTO(reservationService.getReservationById(reservationId)));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<ReservationResponseDTO>> getByCustomer(
            @PathVariable UUID customerId) {
        return ResponseEntity.ok(mapper.entityListToResponseDTOList(
                reservationService.getReservationsByCustomerId(customerId)));
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<ReservationResponseDTO>> getByRestaurant(
            @PathVariable UUID restaurantId) {
        return ResponseEntity.ok(mapper.entityListToResponseDTOList(
                reservationService.getReservationsByRestaurantId(restaurantId)));
    }

    @PostMapping
    public ResponseEntity<ReservationResponseDTO> create(
            @RequestBody ReservationRequestDTO request) {
        Reservation saved = reservationService.createReservation(
                mapper.requestDTOToEntity(request));
        URI location = URI.create("/api/v1/reservations/" + saved.getReservationId().getValue());
        return ResponseEntity.created(location).body(mapper.entityToResponseDTO(saved));
    }

    @PutMapping("/{reservationId}")
    public ResponseEntity<ReservationResponseDTO> update(
            @PathVariable UUID reservationId,
            @RequestBody ReservationRequestDTO request) {
        Reservation updated = reservationService.updateReservation(
                reservationId, mapper.requestDTOToEntity(request));
        return ResponseEntity.ok(mapper.entityToResponseDTO(updated));
    }

    @PatchMapping("/{reservationId}/confirm")
    public ResponseEntity<ReservationResponseDTO> confirm(@PathVariable UUID reservationId) {
        return ResponseEntity.ok(
                mapper.entityToResponseDTO(reservationService.confirmReservation(reservationId)));
    }

    @PatchMapping("/{reservationId}/cancel")
    public ResponseEntity<ReservationResponseDTO> cancel(@PathVariable UUID reservationId) {
        return ResponseEntity.ok(
                mapper.entityToResponseDTO(reservationService.cancelReservation(reservationId)));
    }

    @DeleteMapping("/{reservationId}")
    public ResponseEntity<Void> delete(@PathVariable UUID reservationId) {
        reservationService.deleteReservation(reservationId);
        return ResponseEntity.noContent().build();
    }
}