package com.example.api_gestion_market_2025.service.impl;

import com.example.api_gestion_market_2025.constantes.Constants;
import com.example.api_gestion_market_2025.dao.UsuarioDAO;
import com.example.api_gestion_market_2025.entity.Usuarios;
import com.example.api_gestion_market_2025.security.CustomerDetailService;
import com.example.api_gestion_market_2025.security.jwt.JwtUtil;
import com.example.api_gestion_market_2025.service.UsuarioService;
import com.example.api_gestion_market_2025.util.MarketUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Slf4j  // es para el log
@Service
public class UsuarioServiceImpl implements UsuarioService {
    @Autowired
    private UsuarioDAO usuarioDAO;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private CustomerDetailService customerDetailService;

    @Autowired
    private JwtUtil jwtUtil;
    @Override
    public ResponseEntity<String> singUp(Map<String, String> requestMap) {
        log.info("Ingreso a Registrar Usuario");
        usuarioDAO.save(getUsuariosMap(requestMap));
        log.info("Terminó de Registrar Usuario");
        return MarketUtils.getResponseEntity(Constants.MSG_USUARIO_CREADO, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<String> login(Map<String, String> requestMap) {
        log.info("INGRESO LOGIN");
        try {
            Authentication authentication = authenticationManager.
                    authenticate(new UsernamePasswordAuthenticationToken(requestMap.get("email"), requestMap.get("password")));
            if (authentication.isAuthenticated()){ //se autentico o no?
                if (customerDetailService.getUsuarios().getStatus() == Constants.ACTIVO){
                    return new ResponseEntity<String>(jwtUtil.generateToken(customerDetailService.getUsuarios().getEmail(),
                            customerDetailService.getUsuarios().getRole()),HttpStatus.OK);
                }
            }else {
                return new ResponseEntity<String>("Error al loguearse", HttpStatus.BAD_REQUEST);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<String>("Tu clave esta mal",HttpStatus.BAD_REQUEST);
    }

    @Override
    public List<Usuarios> obtenerTodos() {
        return usuarioDAO.findAll();
    }

    //método para parcear to_do lo que tenemos en el Map a la entidad
    private Usuarios getUsuariosMap(Map<String, String> requestMap) {
        Usuarios usuarios = new Usuarios();
        usuarios.setNombre(requestMap.get("nombre"));
        usuarios.setNumeroContacto(requestMap.get("numeroContacto"));
        usuarios.setEmail(requestMap.get("email"));
        usuarios.setPassword(requestMap.get("password"));
        usuarios.setStatus(Constants.ACTIVO);
        usuarios.setRole(Constants.ROLE_USUARIO);
        return usuarios;
    }
}
