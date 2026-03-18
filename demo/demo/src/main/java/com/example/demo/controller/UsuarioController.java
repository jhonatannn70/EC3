package com.example.demo.controller;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/perfil")
    public Map<String, Object> obtenerPerfil(@AuthenticationPrincipal Object principal) {
        if (principal instanceof OAuth2User oauth2User) {
            // Datos si entras por GitHub
            return oauth2User.getAttributes();
        } else if (principal instanceof UserDetails userDetails) {
            // Datos si entras como 'admin' local
            return Map.of(
                "usuario", userDetails.getUsername(),
                "roles", userDetails.getAuthorities(),
                "tipo_acceso", "LOCAL"
            );
        }
        return Map.of("error", "No hay sesión activa");
    }

    @GetMapping("/lista")
    public List<Usuario> listarTodos() {
        // Cumple con la Tarea 3.1: Listar usuarios registrados en la DB
        return usuarioRepository.findAll();
    }
}