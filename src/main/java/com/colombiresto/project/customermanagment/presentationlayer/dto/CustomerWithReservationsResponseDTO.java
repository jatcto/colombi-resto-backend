package com.colombiresto.project.customermanagment.presentationlayer.dto;

import java.util.List;

public class CustomerWithReservationsResponseDTO {
    private String customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private List<String> dietaryPreferences;
    private List<String> reservationIds;

    public CustomerWithReservationsResponseDTO() {}

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public List<String> getDietaryPreferences() { return dietaryPreferences; }
    public void setDietaryPreferences(List<String> dietaryPreferences) { this.dietaryPreferences = dietaryPreferences; }

    public List<String> getReservationIds() { return reservationIds; }
    public void setReservationIds(List<String> reservationIds) { this.reservationIds = reservationIds; }
}
