package com.ecabs.ridematchingsvc.exception;

public class DriverNotFoundException extends BaseException {

    public DriverNotFoundException(String driverId) {
        super("Driver not found : " + driverId,
                ErrorCode.DRIVER_NOT_FOUND,
                true);
    }
}
