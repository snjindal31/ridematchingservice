package com.ecabs.ridematchingsvc.exception;

public class RideNotFoundException extends BaseException {

    public RideNotFoundException(String rideId) {
        super("Ride not found: " + rideId,
                ErrorCode.RIDE_NOT_FOUND,
                false);
    }
}