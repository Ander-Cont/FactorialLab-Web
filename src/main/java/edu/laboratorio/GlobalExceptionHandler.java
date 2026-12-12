
package edu.laboratorio;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Gestiona los errores de la API REST de forma centralizada.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> manejarArgumentoInvalido(
            IllegalArgumentException excepcion) {

        ErrorResponse respuesta = new ErrorResponse(
                400,
                "Bad Request",
                excepcion.getMessage()
        );

        return ResponseEntity.badRequest().body(respuesta);
    }

    /**
     * Estructura de respuesta para los errores HTTP.
     */
    public record ErrorResponse(
            int status,
            String error,
            String message
    ) {}
}
