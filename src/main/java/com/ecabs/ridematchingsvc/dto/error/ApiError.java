package com.ecabs.ridematchingsvc.dto.error;

public record ApiError(int status, String error, String message, String errorCode, String path) {}
