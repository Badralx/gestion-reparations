package com.reparation.common.dto;

/** Erreur renvoyée par le serveur en JSON. */
public class ApiError {

    public int status;
    public String message;

    public ApiError() {
    }

    public ApiError(int status, String message) {
        this.status = status;
        this.message = message;
    }
}
