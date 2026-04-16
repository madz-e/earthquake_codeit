package com.example.earthquake_codeit.Model.Exceptions;

public class InvalidApiResponseException extends RuntimeException{
    public InvalidApiResponseException() {
        super("The USGS API returned an invalid or null response.");
    }
}
