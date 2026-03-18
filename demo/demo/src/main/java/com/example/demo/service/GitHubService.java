package com.example.demo.service;

import com.example.demo.dto.RepositorioDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.List;

@Service
public class GitHubService {

    @Autowired
    private WebClient webClient;

    public List<RepositorioDTO> obtenerRepositorios(String token) {
        return webClient.get()
                .uri("/user/repos")
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .bodyToFlux(RepositorioDTO.class)
                .collectList()
                .block();
    }

    public RepositorioDTO obtenerUnRepositorio(String token, String owner, String repoName) {
        return webClient.get()
                .uri("/repos/{owner}/{repo}", owner, repoName)
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .bodyToMono(RepositorioDTO.class)
                .block();
    }
}