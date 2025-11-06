package com.example.api_gestion_market_2025.controller;

import com.example.api_gestion_market_2025.constantes.Constants;
import com.example.api_gestion_market_2025.entity.Usuarios;
import com.example.api_gestion_market_2025.service.UsuarioService;
import com.example.api_gestion_market_2025.util.MarketUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/usuarios")
public class UsuariosController {
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/singup")
    public ResponseEntity<String> registrarUsuario(@RequestBody(required = true)Map<String, String> requestMap){
        try {
            return usuarioService.singUp(requestMap);
        }catch (Exception e){
            e.printStackTrace();
        }
        return MarketUtils.getResponseEntity(Constants.ALGO_SALIO_MAL, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody(required = true) Map<String, String> requestMap){
        try{
            return  usuarioService.login(requestMap);
        }catch (Exception e){
            e.printStackTrace();
        }
        return  MarketUtils.getResponseEntity(Constants.ALGO_SALIO_MAL, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @GetMapping("/todos")
    public List<Usuarios> todosUsuarios(){
        List<Usuarios> lst = new ArrayList<>();
        try {
            return usuarioService.obtenerTodos();
        }catch (Exception e){
            e.printStackTrace();
        }
        return lst; //retorna una colección vacía y no un null
    }
}
