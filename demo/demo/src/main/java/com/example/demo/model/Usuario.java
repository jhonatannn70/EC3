package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
@Data
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String githubId; // ID de GitHub

    @Column(nullable = false, length = 100)
    private String username;

    private String email;
    private String avatarUrl;
    
    @Column(length = 500)
    private String accessToken; // Token de GitHub
    
    private LocalDateTime fechaRegistro = LocalDateTime.now();
    
    private String password; // Solo para usuarios locales
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AuthProvider authProvider; // Usa tu Enum AuthProvider.java

    private String role; // Rol del usuario
}