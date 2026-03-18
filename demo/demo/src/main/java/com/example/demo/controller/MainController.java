package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;

@RestController
public class MainController {

    @GetMapping("/")
    public String paginaInicio(Principal principal) {
        if (principal != null) {
            return "<h1>¡Conexión Exitosa!</h1>" +
                   "<p>Hola, <b>" + principal.getName() + "</b>. Tus datos ya están en MySQL.</p>" +
                   "<br><a href='/logout'>Cerrar Sesión</a>";
        }
        return "<h1>Bienvenido</h1><p>Por favor, inicia sesión con GitHub.</p>";
    }
}