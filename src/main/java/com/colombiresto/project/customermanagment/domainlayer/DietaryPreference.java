package com.colombiresto.project.customermanagment.domainlayer;

import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
public class DietaryPreference {

    private String allergy;
    private String preference;

    public DietaryPreference(String allergy, String preference) {
        if (!isValid(preference)) {
            throw new IllegalArgumentException("Dietary preference cannot be blank or invalid.");
        }
        if (!isValid(allergy)) {
            throw new IllegalArgumentException("Dietary allergy cannot be blank or invalid.");
        }
        this.preference = preference.trim();
        this.allergy = allergy.trim();
    }

    public static boolean isValid(String candidate) {
        return candidate != null && !candidate.isBlank();
    }
}