package com.airtribe.learntrack.exception;

// Custom exception for not found entities
public class EntityNotFoundException extends Exception {
    public EntityNotFoundException(String message) {
        super(message);
    }
}

