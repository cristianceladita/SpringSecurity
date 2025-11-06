package com.example.api_gestion_market_2025.service;

import com.example.api_gestion_market_2025.entity.Usuarios;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface UsuarioService {
    ResponseEntity<String> singUp(Map<String, String> requestMap);
    ResponseEntity<String> login(Map<String, String> requestMap);
    List<Usuarios> obtenerTodos();

}
