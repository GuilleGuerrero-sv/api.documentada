package com.grupo.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta de prueba para verificar el funcionamiento de la API")
public class TestResponse {

    @Schema(
        description = "Mensaje que indica si la API está funcionando correctamente",
        example = "API funcionando correctamente desde el Service"
    )
    final private String mensaje;

    public TestResponse(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getMensaje() {
        return mensaje;
    }
}
