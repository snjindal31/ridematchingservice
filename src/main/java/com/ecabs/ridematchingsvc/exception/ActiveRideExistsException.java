package com.ecabs.ridematchingsvc.exception;

public class ActiveRideExistsException extends BaseException {

    public ActiveRideExistsException() {
        super("Active ride exists for the rider",
                ErrorCode.ACTIVE_RIDE_EXISTS,
                true);
    }
}