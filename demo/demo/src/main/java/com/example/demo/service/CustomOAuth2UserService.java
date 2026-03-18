package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.example.demo.model.AuthProvider;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        OAuth2User oAuth2User = super.loadUser(userRequest);
        
        String githubId = oAuth2User.getAttribute("id").toString();
        Usuario usuario = usuarioRepository.findByGithubId(githubId)
                .orElse(new Usuario());

        usuario.setGithubId(githubId);
        usuario.setUsername(oAuth2User.getAttribute("login"));
        usuario.setEmail(oAuth2User.getAttribute("email"));
        usuario.setAvatarUrl(oAuth2User.getAttribute("avatar_url"));
        usuario.setAccessToken(userRequest.getAccessToken().getTokenValue());
        usuario.setAuthProvider(AuthProvider.GITHUB); // "GITHUB" del Enum
        usuario.setRole("ROLE_USER");

        usuarioRepository.save(usuario);
        return oAuth2User;
    }
}