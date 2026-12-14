package com.colombiresto.project.customermanagment.domainlayer;

import jakarta.persistence.*;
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

public class CustomerId {

    @Column(name = "customer_id", unique = true, nullable = false, updatable = false)
    private final UUID value;

    public CustomerId(UUID value) {
        if (value == null) {
            throw new IllegalArgumentException("Customer id is required.");
        }
        this.value = value;
    }

    public static CustomerId generate() {
        return new CustomerId(UUID.randomUUID());
    }
}
