package com.example.demo.controller;

import com.example.demo.dto.RepositorioDTO;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.service.GitHubService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/github")
public class GitHubController {

    @Autowired
    private GitHubService gitHubService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/repositorios")
    public List<RepositorioDTO> listarMisRepos(@AuthenticationPrincipal OAuth2User principal) {
        // Validación de sesión para evitar Error 500
        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Debe iniciar sesión con GitHub");
        }

        String githubId = principal.getAttribute("id").toString();
        Usuario usuario = usuarioRepository.findByGithubId(githubId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no registrado en la DB"));

        return gitHubService.obtenerRepositorios(usuario.getAccessToken());
    }

    @GetMapping("/repositorio/{nombre}")
    public RepositorioDTO obtenerUnRepo(@AuthenticationPrincipal OAuth2User principal, @PathVariable String nombre) {
        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Inicie sesión con GitHub para esta acción");
        }

        String githubId = principal.getAttribute("id").toString();
        String owner = principal.getAttribute("login").toString();

        Usuario usuario = usuarioRepository.findByGithubId(githubId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        try {
            return gitHubService.obtenerUnRepositorio(usuario.getAccessToken(), owner, nombre);
        } catch (Exception e) {
            // EVIDENCIA 3.4: Manejo de error 404 para repositorio no encontrado
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El repositorio '" + nombre + "' no existe.");
        }
    }
}