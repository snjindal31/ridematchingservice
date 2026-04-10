package com.ecabs.ridematchingsvc.exception;

public class RideAlreadyCompleted extends BaseException {

    public RideAlreadyCompleted() {
        super("Ride already completed",
                ErrorCode.RIDE_ALREADY_COMPLETED,
                true);
    }
}