package com.proje.projectcrud.controller;

import com.proje.projectcrud.dto.LoginRequest;
import com.proje.projectcrud.dto.UsuarioValidacionDTO;
import com.proje.projectcrud.service.UsuarioService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<UsuarioValidacionDTO> login(@RequestBody LoginRequest request) {

        if (request.getLogin() == null || request.getPassword() == null) {
            return ResponseEntity.badRequest().body(
                    new UsuarioValidacionDTO(0, "Login y password son requeridos")
            );
        }

        UsuarioValidacionDTO response =
                usuarioService.validarUsuario(
                        request.getLogin(),
                        request.getPassword()
                );


        return ResponseEntity.ok(response);
    }
}