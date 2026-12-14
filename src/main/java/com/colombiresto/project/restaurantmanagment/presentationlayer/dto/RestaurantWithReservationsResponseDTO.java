package com.colombiresto.project.restaurantmanagment.presentationlayer.dto;

import com.colombiresto.project.reservationmanagment.presentationlayer.dto.ReservationResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantWithReservationsResponseDTO {
    private RestaurantResponseDTO restaurant;
    private List<ReservationResponseDTO> reservations;
}