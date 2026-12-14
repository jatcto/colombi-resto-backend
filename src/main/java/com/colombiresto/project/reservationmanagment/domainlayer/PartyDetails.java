package com.colombiresto.project.reservationmanagment.domainlayer;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Embeddable
@Getter
@ToString
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED, force = true)
public class PartyDetails {

    @Column(name = "party_size", nullable = false)
    private final int partySize;

    @Column(name = "special_notes")
    private final String specialNotes;

    public PartyDetails(int partySize, String specialNotes) {
        if (partySize <= 0) {
            throw new IllegalArgumentException("Party size must be greater than zero.");
        }
        this.partySize = partySize;
        this.specialNotes = specialNotes == null ? "" : specialNotes.trim();
    }
}
