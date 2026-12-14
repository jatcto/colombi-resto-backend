package com.colombiresto.project.restaurantmanagment.domainlayer;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.util.UUID;

@Embeddable
@Getter
@AllArgsConstructor
@EqualsAndHashCode
public class RestaurantId {

    @Column(name = "Restaurant_id")
    private UUID value;

    public RestaurantId() {
        this.value = UUID.randomUUID();
    }
}