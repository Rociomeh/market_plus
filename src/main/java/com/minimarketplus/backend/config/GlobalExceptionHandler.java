package com.minimarketplus.backend.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<String, String>> handleAccessDenied(AccessDeniedException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Acceso Denegado"); // <-- Cambiar .add por .put
        error.put("mensaje", "No posee los privilegios requeridos para ejecutar esta acción.");
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    // Captura cualquier otro error genérico evitando fugas de información técnica del backend
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGenericException(Exception ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Error Interno del Sistema");
        error.put("mensaje", "Ocurrió un problema inesperado. Por favor intente más tarde.");
        // Nota: Puedes registrar internamente 'ex.getMessage()' en el logger, pero nunca enviarlo al cliente.
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}