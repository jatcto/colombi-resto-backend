package com.colombiresto.project.restaurantmanagment.presentationlayer.dto;

import com.colombiresto.project.restaurantmanagment.domainlayer.DayOfWeek;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OperatingHourDTO {
    @NotNull
    private DayOfWeek day;
    @NotNull
    private LocalTime openTime;
    @NotNull
    private LocalTime closeTime;
}