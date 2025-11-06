package com.example.api_gestion_market_2025.entity;


import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@NamedQuery(name = "Usuario.findByEmail", query = "select u from Usuarios u where u.email=:email")
@Entity
@Getter
@Setter
public class Usuarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int usuarioId;
    private String email;
    private String nombre;
    private String numeroContacto;
    private String password;
    private String role;
    private int status;

}