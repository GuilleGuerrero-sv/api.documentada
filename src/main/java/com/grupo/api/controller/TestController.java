package com.grupo.api.controller;

import com.grupo.api.dto.TestResponse;
import com.grupo.api.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.springframework.http.ResponseEntity;


@RestController
public class TestController {

    @Autowired
    private TestService testService;

    @Operation(
        summary = "Prueba de funcionamiento de la API",
        description = "Endpoint que verifica que la API y el Service están funcionando correctamente"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "La API respondió correctamente")
    })
   @GetMapping("/test")
        public ResponseEntity<TestResponse> test() {
            return ResponseEntity.ok(
                new TestResponse(testService.mensaje())
            );
}

}
