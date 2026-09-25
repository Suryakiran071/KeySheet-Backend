package com.keysheet.demo.exception;

public class SetlistNotFoundException extends RuntimeException {
    public SetlistNotFoundException(Long id) {

        super("Setlist with id "+id+" is not found.");
    }
}
