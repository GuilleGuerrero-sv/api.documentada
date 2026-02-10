package com.grupo.api.service;

import org.springframework.stereotype.Service;

@Service
public class TestService {

 /**
 * Retorna un mensaje indicando que la API está funcionando correctamente.
 *
 * @return mensaje de estado de la API
 */
public String mensaje() {
    return "API funcionando correctamente desde el Service";
}

}

