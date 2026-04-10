package com.ecabs.ridematchingsvc.exception;

public enum ErrorCode {

    // Business errors
    DRIVER_NOT_AVAILABLE,
    DRIVER_ALREADY_ASSIGNED,
    ACTIVE_RIDE_EXISTS,
    RIDE_ALREADY_COMPLETED,

    // Resource errors
    RIDE_NOT_FOUND,
    DRIVER_NOT_FOUND,

    // Validation
    VALIDATION_ERROR,
    INVALID_REQUEST,

    // System
    INTERNAL_ERROR
}
