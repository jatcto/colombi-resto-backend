package com.colombiresto.project.customermanagment.domainlayer;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Email;
import lombok.*;

@Embeddable
@Getter
@ToString
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
public class ContactInfo {

    private static final String PHONE_PATTERN = "^\\+?[0-9 ()-]{7,15}$";

    @Column(name = "email", nullable = false, unique = true)
    @Email
    private String email;

    @Column(name = "phone_number", nullable = false)
    private String phone;

    public ContactInfo(String phone) {
        if (phone == null || !phone.matches(PHONE_PATTERN)) {
            throw new IllegalArgumentException("Invalid phone number format: " + phone);
        }
        this.phone = phone.trim();
    }

    public ContactInfo(String email, String phone) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required.");
        }
        if (phone == null || !phone.matches(PHONE_PATTERN)) {
            throw new IllegalArgumentException("Invalid phone number format: " + phone);
        }
        this.email = email.trim();
        this.phone = phone.trim();
    }

    public boolean isBlank() {
        return this.email == null || this.email.isBlank();
    }
}
