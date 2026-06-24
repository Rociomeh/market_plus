package com.minimarketplus.backend.controller;

//import com.minimarketplus.backend.repository.RolRepository;
import com.minimarketplus.backend.model.Rol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import com.minimarketplus.backend.repository.UsuarioRepository;
import com.minimarketplus.backend.model.Usuario; 

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

@SpringBootTest
@AutoConfigureMockMvc
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository usuarioRepository; 

    @Autowired
    private PasswordEncoder passwordEncoder; 

    @BeforeEach
    public void setUp() {
        usuarioRepository.deleteAll(); 
    
        Usuario admin = new Usuario();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("password"));
        admin.setRol(new Rol("ADMIN")); 
        
        usuarioRepository.save(admin); 
    }

    @Test
    public void testLoginExitoso() throws Exception {
        String loginJson = "{\"username\":\"admin\",\"password\":\"password\"}";

        mockMvc.perform(post("/api/auth/login")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginJson))
                .andExpect(status().isOk()); 
    }

    @Test
    public void testLoginFallido_CredencialesInvalidas() throws Exception {
        String loginInvalidoJson = "{\"username\":\"user_invalido\",\"password\":\"incorrecta\"}";

        mockMvc.perform(post("/api/auth/login")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginInvalidoJson))
                .andExpect(status().isUnauthorized()); 
    }
}