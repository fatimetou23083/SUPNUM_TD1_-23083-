package com.supnum.server_management.exception;

/**
 * Exception levée lorsqu'une ressource métier est introuvable.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}

