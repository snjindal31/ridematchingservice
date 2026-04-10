package com.ecabs.ridematchingsvc.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RideRequest {

    @NotNull
    private String riderId;

    @NotNull
    private double x;

    @NotNull
    private double y;
}