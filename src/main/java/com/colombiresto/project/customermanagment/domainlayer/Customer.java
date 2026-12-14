package com.colombiresto.project.customermanagment.domainlayer;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "customers")
@Getter
@ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Embedded
    private CustomerId customerId;

    @Embedded
    private Name fullName;

    @Valid
    @Embedded
    private ContactInfo contactInfo;

    @ElementCollection
    @CollectionTable(name = "customer_dietary_preferences",
            joinColumns = @JoinColumn(name = "customer_id"))
    @Getter(AccessLevel.NONE)
    private Set<DietaryPreference> dietaryPreferences = new HashSet<>();

    public Customer(CustomerId customerId, Name fullName, ContactInfo contactInfo) {
        if (customerId == null) {
            throw new IllegalArgumentException("Customer ID is required.");
        }
        if (fullName == null) {
            throw new IllegalArgumentException("Name is required.");
        }
        if (contactInfo == null) {
            throw new IllegalArgumentException("Contact info is required.");
        }
        this.customerId = customerId;
        this.fullName = fullName;
        this.contactInfo = contactInfo;
    }

    public Customer(Name fullName, ContactInfo contactInfo) {
        this(CustomerId.generate(), fullName, contactInfo);
    }

    public Set<DietaryPreference> getDietaryPreferences() {
        return Set.copyOf(dietaryPreferences);
    }

    public void update(Name fullName, ContactInfo contactInfo,
                       Set<DietaryPreference> preferences) {
        this.fullName = fullName;
        this.contactInfo = contactInfo;
        this.dietaryPreferences.clear();
        this.dietaryPreferences.addAll(preferences);
    }

    public void addDietaryPreference(DietaryPreference preference) {
        if (preference == null) {
            throw new IllegalArgumentException("Dietary preference cannot be null.");
        }
        if (dietaryPreferences.contains(preference)) {
            throw new IllegalStateException("Preference already exists for this customer.");
        }
        dietaryPreferences.add(preference);
    }

    public void removeDietaryPreference(DietaryPreference preference) {
        if (preference != null) {
            dietaryPreferences.remove(preference);
        }
    }
}