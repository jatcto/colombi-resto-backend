package com.colombiresto.project.restaurantmanagment.domainlayer;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "restaurants")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Embedded
    private RestaurantId restaurantId;

    private String name;

    @Embedded
    private Address address;

    private int capacity;

    @ElementCollection
    @CollectionTable(name = "operating_hours",
            joinColumns = @JoinColumn(name = "restaurant_id"))
    private List<OperatingHour> operatingHours;

    @ElementCollection
    @CollectionTable(name = "menu_items",
            joinColumns = @JoinColumn(name = "restaurant_id"))
    private List<Dish> menuItems;

    private Restaurant(RestaurantId restaurantId, String name, Address address,
                       int capacity, List<OperatingHour> operatingHours,
                       List<Dish> menuItems) {
        this.restaurantId = restaurantId;
        update(name, address, capacity, operatingHours, menuItems);
    }

    public static Restaurant create(String name, Address address, int capacity,
                                    List<OperatingHour> operatingHours,
                                    List<Dish> menuItems) {
        return new Restaurant(new RestaurantId(), name, address, capacity,
                operatingHours, menuItems);
    }

    public static Restaurant reconstitute(RestaurantId id, String name, Address address,
                                          int capacity,
                                          List<OperatingHour> operatingHours,
                                          List<Dish> menuItems) {
        return new Restaurant(id, name, address, capacity, operatingHours, menuItems);
    }

    public void update(String name, Address address, int capacity,
                       List<OperatingHour> operatingHours, List<Dish> menuItems) {
        if (address == null) {
            throw new IllegalArgumentException("address is required");
        }
        if (operatingHours == null || operatingHours.isEmpty()) {
            throw new IllegalArgumentException("A restaurant needs at least one operating hour");
        }
        for (OperatingHour hour : operatingHours) {
            if (!hour.getCloseTime().isAfter(hour.getOpenTime())) {
                throw new IllegalArgumentException("closeTime must be after openTime");
            }
        }
        if (menuItems != null && menuItems.stream().anyMatch(d -> !d.getPrice().isValid())) {
            throw new IllegalArgumentException("Every dish needs a valid price");
        }

        this.name = requireNonBlank(name);
        this.address = address;
        this.capacity = requirePositive(capacity);
        this.operatingHours = new ArrayList<>(operatingHours);
        this.menuItems = menuItems == null ? new ArrayList<>() : new ArrayList<>(menuItems);
    }

    public void updateCapacity(int newCapacity) {
        this.capacity = requirePositive(newCapacity);
    }

    public void addDish(Dish dish) {
        if (dish == null) {
            throw new IllegalArgumentException("dish is required");
        }
        this.menuItems.add(dish);
    }

    public void removeDish(Dish dish) {
        menuItems.remove(dish);
    }

    public boolean isOpenAt(DayOfWeek day, LocalTime time) {
        return operatingHours.stream()
                .anyMatch(h -> h.getDay() == day && h.isOpenAt(time));
    }

    public List<OperatingHour> getOperatingHours() {
        return Collections.unmodifiableList(operatingHours);
    }

    public List<Dish> getMenuItems() {
        return Collections.unmodifiableList(menuItems);
    }

    private static String requireNonBlank(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        return value;
    }

    private static int requirePositive(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("capacity must be greater than 0");
        }
        return value;
    }
}