package com.colombiresto.project.restaurantmanagment.businesslogiclayer;

import com.colombiresto.project.restaurantmanagment.domainlayer.Restaurant;

import java.util.List;
import java.util.UUID;

public interface RestaurantService {
    List<Restaurant> getAllRestaurants();
    Restaurant getRestaurantById(UUID restaurantId);
    Restaurant createRestaurant(Restaurant restaurant);
    Restaurant updateRestaurant(UUID restaurantId, Restaurant updated);
    void deleteRestaurant(UUID restaurantId);
}