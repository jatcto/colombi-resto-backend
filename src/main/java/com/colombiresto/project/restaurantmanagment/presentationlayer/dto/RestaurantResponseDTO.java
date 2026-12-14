package com.colombiresto.project.restaurantmanagment.presentationlayer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantResponseDTO {
    private UUID restaurantId;
    private String name;
    private AddressDTO address;
    private int capacity;
    private List<OperatingHourDTO> operatingHours;
    private List<DishDTO> menuItems;
}