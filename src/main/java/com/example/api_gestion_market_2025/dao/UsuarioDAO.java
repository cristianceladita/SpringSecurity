package com.example.api_gestion_market_2025.dao;

import com.example.api_gestion_market_2025.entity.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioDAO extends JpaRepository<Usuarios,Integer> {
    Usuarios findByEmail(@Param("email") String email); //@Param es para proporcionar el query especifico
}
