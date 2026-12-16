package com.reparation.service;

/** Élément introuvable. Le serveur la renvoie en HTTP 404. */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}
