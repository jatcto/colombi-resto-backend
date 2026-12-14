package com.colombiresto.project.restaurantmanagment.presentationlayer.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantRequestDTO {
    @NotBlank
    private String name;
    @NotNull
    @Valid
    private AddressDTO address;
    @Positive
    private int capacity;
    @NotEmpty
    private List<@NotNull @Valid OperatingHourDTO> operatingHours;
    private List<@NotNull @Valid DishDTO> menuItems;
}