package com.example.api_gestion_market_2025.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;


@Service
public class JwtUtil {
    private String token_secret = "BootCampGrupo2";

    //devuelve del claim solo un valor, sin el key, por ejemplo puede devolver la fecha de expiración
    public <T> T extractClaims(String token, Function<Claims, T> claimsResolver){
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public Claims extractAllClaims(String token) { // método para extraer to_do el body o payload
        return Jwts.parser().setSigningKey(token_secret).parseClaimsJws(token).getBody();
    }

    public Date extractExpiration(String token){
        return extractClaims(token, Claims::getExpiration); //le mandamos un token y le pedimos que nos devuelva la fecha de expiración del claims
    }
    public String extractUserName(String token){
        return extractClaims(token, Claims::getSubject); // le mandamos el token y le pedimos que nos devuelva el sujeto del Claims
    }
    public Boolean isTokenExpired(String token){
        return extractExpiration(token).before(new Date());
    }
    public String createToken(Map<String, Object> claims, String subject){ // creamos la estructura
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 600000 ))  //1 hora = 100*60*60*10, 60000 es un min
                .signWith(SignatureAlgorithm.HS256,token_secret).compact(); //compact() es para ejecutar
    }

    public String generateToken(String userNAme, String role){ // completamos todos los datos para decir que ya tenemos el token generado
        Map<String, Object> claims = new HashMap<>();
        claims.put("role",role);
        return createToken(claims, userNAme);
    }

    //este sería la la validación del token si no pidieran aumentar un claim

    public Boolean validateToken(String token, UserDetails userDetails){ //UserDatails es una clase que hace referencia a la base de datos
        final String userName = extractUserName(token);
        return (userName.equals(userDetails.getUsername())&& !isTokenExpired(token)); // si el userName del token es igual al username de la base de datos &&...
    }

//---------------------------------------------------------------------------------------------------------
    /*
    //GENERAR UN TOKEN CON UN CLAIMS ADICIONAL scope: tokenpublic
    //EL TOKEN V2 NO DEBE TENER EL MISMO PODER DEL TOKEN V1
    //EL TOKEN V1 NO DEBE TENER ACCESO AL VALIDARTOKENV2

    public Boolean validateToken(String token, UserDetails userDetails) throws Exception {
        final String userNAme = extractUserName(token);
        Claims claims = extractAllClaims(token);
        if (claims.containsKey("scope")){ // la generateToken funciona en esta validación más no el generateTokenv2
            throw new Exception();
        }
        return (userNAme.equals(userDetails.getUsername())&& !isTokenExpired(token));
    }
    public String generateTokenv2(String userNAme, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);
        claims.put("scope", "TOKENPUBLIC"); //Se incerta un claims adicional
        return createToken(claims, userNAme);
    }
    public Boolean validateTokenv2(String token, UserDetails userDetails){ //esto sería nuestra validacion para nuestro token público
        final String userNAme = extractUserName(token);
        Claims claims = extractAllClaims(token);
        if (claims.containsKey("scope")){ //la generateToken no puede funcionar en nuestra validación pública, generateTokenv2 si funciona aqui
            return (userNAme.equals(userDetails.getUsername())&& !isTokenExpired(token));
        }
        return null;
    }

    */

}
