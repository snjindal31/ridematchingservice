package com.ecabs.ridematchingsvc.mapper;

import com.ecabs.ridematchingsvc.domain.model.Ride;
import com.ecabs.ridematchingsvc.dto.response.RideResponse;

public class RideMapper {

    public static RideResponse toResponse(Ride ride) {
        return new RideResponse(
                ride.getId(),
                ride.getDriverId(),
                ride.getRiderId(),
                ride.getStatus().toString()
        );
    }
}
