package com.reparation.service;

/** Erreur métier (règle non respectée). Le serveur la renvoie en HTTP 400. */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}
