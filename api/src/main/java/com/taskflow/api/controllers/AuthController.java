package com.taskflow.api.controllers;

import com.taskflow.api.dto.AuthResponseDTO;
import com.taskflow.api.dto.LoginRequestDTO;
import com.taskflow.api.security.JwtProvider;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(
        name = "Autenticación",
        description = "Endpoints para inicio de sesión y emisión de tokens JWT"
)
public class AuthController {

    private final JwtProvider jwtProvider;

    public AuthController(JwtProvider jwtProvider) {
        this.jwtProvider = jwtProvider;
    }

    @PostMapping("/login")
    @Operation(
            summary = "Iniciar sesión",
            description = "Autentica al usuario con credenciales y emite un Token JWT."
    )
    public ResponseEntity<AuthResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO loginRequest
    ) {

        String user = loginRequest.username();
        String pass = loginRequest.password();
        String role = null;

        if ("admin".equals(user) && "admin123".equals(pass)) {
            role = "ADMIN";
        } else if ("user".equals(user) && "user123".equals(pass)) {
            role = "USER";
        } else if ("dev".equals(user) && "dev123".equals(pass)) {
            role = "DEV";
        }

        if (role != null) {
            String token = jwtProvider.generateToken(user, role);
            return ResponseEntity.ok(new AuthResponseDTO(token));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }


}