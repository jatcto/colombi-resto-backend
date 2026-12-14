package com.colombiresto.project.restaurantmanagment.businesslogiclayer;

import com.colombiresto.project.exception.ConflictException;
import com.colombiresto.project.exception.ResourceNotFoundException;
import com.colombiresto.project.reservationmanagment.repositorylayer.ReservationRepository;
import com.colombiresto.project.restaurantmanagment.domainlayer.Restaurant;
import com.colombiresto.project.restaurantmanagment.repositorylayer.RestaurantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final ReservationRepository reservationRepository;

    public RestaurantServiceImpl(RestaurantRepository restaurantRepository,
                                 ReservationRepository reservationRepository) {
        this.restaurantRepository = restaurantRepository;
        this.reservationRepository = reservationRepository;
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    @Override
    public Restaurant getRestaurantById(UUID restaurantId) {
        return restaurantRepository.findByRestaurantIdValue(restaurantId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Restaurant " + restaurantId + " not found"));
    }

    @Override
    public Restaurant createRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    @Override
    public Restaurant updateRestaurant(UUID restaurantId, Restaurant updated) {
        // Change the existing object so it keeps its database id and RestaurantId
        Restaurant existing = getRestaurantById(restaurantId);
        existing.update(updated.getName(),
                updated.getAddress(),
                updated.getCapacity(),
                updated.getOperatingHours(),
                updated.getMenuItems());
        return restaurantRepository.save(existing);
    }

    @Override
    public void deleteRestaurant(UUID restaurantId) {
        Restaurant existing = getRestaurantById(restaurantId);
        if (!reservationRepository.findAllByRestaurantIdValue(restaurantId).isEmpty()) {
            throw new ConflictException(
                    "Cannot delete " + existing.getName() + ": it still has reservations. Delete or cancel them first.");
        }
        restaurantRepository.delete(existing);
    }
}
