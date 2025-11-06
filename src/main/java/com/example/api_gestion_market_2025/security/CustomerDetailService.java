package com.example.api_gestion_market_2025.security;

import com.example.api_gestion_market_2025.dao.UsuarioDAO;
import com.example.api_gestion_market_2025.entity.Usuarios;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Objects;

@Slf4j
@Service
public class CustomerDetailService implements UserDetailsService {  //UserDatailService es una interfaz de spring security
    @Autowired
    private UsuarioDAO usuarioDAO;  // para que interactue con la base de datos

    private Usuarios usuarios;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException { //spring seurity en esta clase  encuentra al usuario con su username y devuelve al usuario transformado en su clase propia de spring security
        log.info("Ingresando a loadUserByUsername: ", username);
        usuarios = usuarioDAO.findByEmail(username);
        if (!Objects.isNull(usuarios)) {// lo que se recupero no es nulo
            return new User(usuarios.getEmail(), usuarios.getPassword(), new ArrayList<>());
        }else{
            throw new UsernameNotFoundException("Usuario no encontrado");
        }
            //User() es una clase de spring security que sirve para crear un nuevo usuario y te pide username(que vendría a ser el email para nosotros), password y los permisos(como todavía no tenemos esos datos ponemos declaramos un arrayList porq eso es lo que espera el método)
    }

    public Usuarios getUsuarios() {
        return usuarios;
    }
}

//este metodo sirve para identificar al usuario en el contexto de seguridad