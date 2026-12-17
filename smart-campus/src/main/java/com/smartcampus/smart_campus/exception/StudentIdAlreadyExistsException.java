package com.smartcampus.smart_campus.exception;

public class StudentIdAlreadyExistsException extends RuntimeException{
    public StudentIdAlreadyExistsException(String message) {
        super(message);
    }
}
