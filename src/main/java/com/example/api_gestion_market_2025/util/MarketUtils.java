package com.example.api_gestion_market_2025.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class MarketUtils {

    private MarketUtils(){

    }
    public static ResponseEntity<String> getResponseEntity(String message, HttpStatus httpStatus){
        return new ResponseEntity<String>("Mensaje: " + message, httpStatus);
    }
}
