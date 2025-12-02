package com.pasteleriamilsabores.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pasteleriamilsabores.model.Usuario;
import com.pasteleriamilsabores.security.JwtUtil;
import com.pasteleriamilsabores.service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Auth Controller", description = "Endpoints para el registro, login y tokens")
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "Registrar nuevo usuario")
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        String roles = body.getOrDefault("roles", "ROLE_USER");

        Usuario usuario = new Usuario(username, password, roles);
        Usuario saved = usuarioService.saveUsuario(usuario);
        return ResponseEntity.ok(Map.of("id", saved.getId(), "username", saved.getUsername()));
    }



    @Operation(summary = "Login de usuario")
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password));

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String accessToken = jwtUtil.generateToken(userDetails);
        String refreshToken = jwtUtil.generateRefreshToken(userDetails);

        return ResponseEntity.ok(Map.of("accessToken", accessToken, "refreshToken", refreshToken));
    }


    @Operation(summary = "Refrescar token de acceso")
    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody Map<String, String> body) {
        String refreshToken = body.get("refreshToken");
        try {
            String username = jwtUtil.extractUsername(refreshToken);
            UserDetails userDetails = usuarioService.loadUserByUsername(username);
            if (jwtUtil.validateToken(refreshToken, userDetails)) {
                String newAccess = jwtUtil.generateToken(userDetails);
                return ResponseEntity.ok(Map.of("accessToken", newAccess));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Refresh token inválido"));
        }
        return ResponseEntity.badRequest().body(Map.of("error", "Refresh token inválido"));
    }
}
