package com.colombiresto.project.reservationmanagment.businesslogiclayer;

import com.colombiresto.project.reservationmanagment.domainlayer.*;
import com.colombiresto.project.reservationmanagment.presentationlayer.dto.ReservationRequestDTO;
import com.colombiresto.project.reservationmanagment.presentationlayer.dto.ReservationResponseDTO;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ReservationDataMapper {

    public ReservationResponseDTO entityToResponseDTO(Reservation reservation) {
        if (reservation == null) return null;

        ReservationResponseDTO dto = new ReservationResponseDTO();
        dto.setReservationId(reservation.getReservationId().getValue());
        dto.setCustomerId(reservation.getCustomerId().getValue());
        dto.setRestaurantId(reservation.getRestaurantId().getValue());
        dto.setPartySize(reservation.getPartyDetails().getPartySize());
        dto.setSpecialNotes(reservation.getPartyDetails().getSpecialNotes());
        dto.setStartTime(reservation.getTimeSlot().getStartTime());
        dto.setEndTime(reservation.getTimeSlot().getEndTime());
        dto.setStatus(reservation.getStatus().name());
        return dto;
    }

    public List<ReservationResponseDTO> entityListToResponseDTOList(List<Reservation> reservations) {
        return reservations.stream()
                .map(this::entityToResponseDTO)
                .collect(Collectors.toList());
    }

    public Reservation requestDTOToEntity(ReservationRequestDTO dto) {
        if (dto == null) return null;

        CustomerId customerId = new CustomerId(dto.getCustomerId());
        RestaurantId restaurantId = new RestaurantId(dto.getRestaurantId());
        PartyDetails partyDetails = new PartyDetails(dto.getPartySize(), dto.getSpecialNotes());
        TimeSlot timeSlot = new TimeSlot(dto.getStartTime(), dto.getEndTime());

        return new Reservation(customerId, restaurantId, partyDetails, timeSlot);
    }
}