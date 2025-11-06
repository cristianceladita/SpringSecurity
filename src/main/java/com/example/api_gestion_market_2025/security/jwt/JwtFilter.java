package com.example.api_gestion_market_2025.security.jwt;

import com.example.api_gestion_market_2025.security.CustomerDetailService;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@Component
public class JwtFilter extends OncePerRequestFilter { // cada petición llega primero a este método

    @Autowired
    private JwtUtil jwtUtil; // para obtener el username

    private String username = null;

    Claims claims = null; // no se pone private porque es público osea lo podemos instanciar donde queramos

    @Autowired
    private CustomerDetailService customerDetailService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        if (request.getServletPath().matches("/usuarios/singup|/usuarios/login")){ //excluyen las urls osea no necesitan token para ejecutar
            filterChain.doFilter(request,response); //se deja pasar esas dos solicitudes request y que haya una respuesta, sin pedir token
        }else { // antes de ejecutar se necesita hacer ciertas validaciones
            String authorizationHeader = request.getHeader("Authorization"); //extraemos el token (Authorization es el key del token)
            String token = null;

            if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")){ //el token esta después de la palabra bearer por eso se hace un recorte despues del caracter 7mo
                token = authorizationHeader.substring(7);// se va a cortar después del 7mo caracter
                username = jwtUtil.extractUserName(token); //sacamos del token el usuario
                claims = jwtUtil.extractAllClaims(token);
            }

            //le diremos a spring quien esta iniciando sesión, para que tenga los datos de nuestro usuario
            if (username != null && SecurityContextHolder.getContext().getAuthentication()==null) { //le diremos a spring que nos traiga la autenticación, y le diremos si la autenticación es nula osea que nadie se ha autentificado anteriormente
                UserDetails userDetails = customerDetailService.loadUserByUsername(username); //aqui spring security busca los datos del usuario de la base de datos
                if (jwtUtil.validateToken(token, userDetails)) { //validamos el token(que no este expirado) y el userdatail(usuario que este loguenadose sea el mismo del token)
                    UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken =  //hacemos la instancia para setear la autenticación
                            new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

                    new WebAuthenticationDetailsSource().buildDetails(request); //capturamos todos los detalles del header del request para setearle el contexto
                    SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
                }
            }
            filterChain.doFilter(request,response); //ejecutamos la solicitud
        }
    }
}
//request es para todas las urls que no hacen token