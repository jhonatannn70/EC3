package com.example.demo;

import com.example.demo.model.Usuario;
import com.example.demo.model.AuthProvider;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UsuarioRepository repo, PasswordEncoder encoder) {
        return args -> {
            // Esto asegura que cada vez que reinicies, el usuario 'admin' exista con la clave '123456'
            repo.findByUsername("admin").ifPresent(repo::delete); 
            
            Usuario u = new Usuario();
            u.setUsername("admin");
            u.setPassword(encoder.encode("123456")); // IMPORTANTE: Encriptar la clave
            u.setRole("ROLE_ADMIN");
            u.setAuthProvider(AuthProvider.LOCAL); // Asegúrate que tu Enum tenga LOCAL
            repo.save(u);
            
            System.out.println(">>> USUARIO ADMIN CREADO EXITOSAMENTE <<<");
        };
    }
}