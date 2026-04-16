package com.example.earthquake_codeit.Model.Exceptions;

public class ApiUnavailableException extends RuntimeException {
    public ApiUnavailableException() {
        super("USGS Api is unavailable.");
    }
}
