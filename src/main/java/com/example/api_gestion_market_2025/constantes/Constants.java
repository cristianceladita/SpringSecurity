package com.example.api_gestion_market_2025.constantes;

public class Constants {
    public static final String ALGO_SALIO_MAL = "Algo salio mal";
    public static final String DATA_INVALIDA = "Datos Inválidos";
    public static final Integer ACTIVO = 1;
    public static final Integer INACTIVO = 2;
    public static final String ROLE_USUARIO = "user";

    //Mensajeria

    public static final String MSG_USUARIO_CREADO = "Usuario Registrado con éxito";

    private Constants() { //construtor privado para que ya no se pueda crear objetos de Constants
        throw new IllegalStateException("Utility class");
    }
}
