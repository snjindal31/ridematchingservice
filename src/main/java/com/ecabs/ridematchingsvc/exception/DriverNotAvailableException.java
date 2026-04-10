package com.ecabs.ridematchingsvc.exception;

public class DriverNotAvailableException extends BaseException {

    public DriverNotAvailableException() {
        super("No drivers available",
                ErrorCode.DRIVER_NOT_AVAILABLE,
                true);
    }
}
