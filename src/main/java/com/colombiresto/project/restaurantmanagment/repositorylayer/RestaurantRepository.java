package com.colombiresto.project.restaurantmanagment.repositorylayer;

import com.colombiresto.project.restaurantmanagment.domainlayer.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer> {
    Optional<Restaurant> findByRestaurantIdValue(UUID value);
}