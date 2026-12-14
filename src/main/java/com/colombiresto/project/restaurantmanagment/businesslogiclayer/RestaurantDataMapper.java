package com.colombiresto.project.restaurantmanagment.businesslogiclayer;

import com.colombiresto.project.restaurantmanagment.domainlayer.*;
import com.colombiresto.project.restaurantmanagment.presentationlayer.dto.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RestaurantDataMapper {

    public RestaurantResponseDTO entityToResponseDTO(Restaurant restaurant) {
        Address address = restaurant.getAddress();

        return new RestaurantResponseDTO(
                restaurant.getRestaurantId().getValue(),
                restaurant.getName(),
                new AddressDTO(address.getStreet(), address.getCity(), address.getPostalCode()),
                restaurant.getCapacity(),
                restaurant.getOperatingHours().stream()
                        .map(h -> new OperatingHourDTO(h.getDay(), h.getOpenTime(), h.getCloseTime()))
                        .toList(),
                restaurant.getMenuItems().stream()
                        .map(d -> new DishDTO(d.getTitle(), d.getPrice().getAmount(),
                                d.getPrice().getCurrency()))
                        .toList());
    }

    public List<RestaurantResponseDTO> entityListToResponseDTOList(List<Restaurant> restaurants) {
        return restaurants.stream().map(this::entityToResponseDTO).toList();
    }

    public Restaurant requestDTOToEntity(RestaurantRequestDTO dto) {
        AddressDTO address = dto.getAddress();

        List<OperatingHour> hours = dto.getOperatingHours().stream()
                .map(h -> new OperatingHour(h.getDay(), h.getOpenTime(), h.getCloseTime()))
                .toList();

        List<Dish> menu = dto.getMenuItems() == null ? List.of()
                : dto.getMenuItems().stream()
                .map(d -> new Dish(d.getTitle(), new Money(d.getAmount(), d.getCurrency())))
                .toList();

        return Restaurant.create(dto.getName(),
                new Address(address.getStreet(), address.getCity(), address.getPostalCode()),
                dto.getCapacity(), hours, menu);
    }
}