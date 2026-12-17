package com.smartcampus.smart_campus.exception;

public class InvalidServiceRequestStatusException extends RuntimeException {
    public InvalidServiceRequestStatusException(String message) {
        super(message);
    }
}