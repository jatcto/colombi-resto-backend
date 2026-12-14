package com.colombiresto.project.reservationmanagment.domainlayer;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.UUID;

@Embeddable
@Getter
@ToString
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
public class RestaurantId {

    @Column(name = "restaurant_id", nullable = false)
    private final UUID value;

    public RestaurantId(UUID value) {
        if (value == null) {
            throw new IllegalArgumentException("Restaurant id is required.");
        }
        this.value = value;
    }
}