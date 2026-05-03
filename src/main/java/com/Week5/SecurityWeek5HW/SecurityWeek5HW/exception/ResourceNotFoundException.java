package com.Week5.SecurityWeek5HW.SecurityWeek5HW.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
