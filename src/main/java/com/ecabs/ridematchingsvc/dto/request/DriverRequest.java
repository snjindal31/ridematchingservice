package com.ecabs.ridematchingsvc.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DriverRequest {

    @NotNull
    private String id;

    private double x;

    private double y;

    private boolean available;
}
