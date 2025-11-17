package br.com.joingreen.controller;

import br.com.joingreen.dto.LoginRequestDTO;
import br.com.joingreen.dto.LoginResponseDTO;
import br.com.joingreen.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto) {
        LoginResponseDTO response = authService.login(dto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        // JWT stateless: o front apenas descarta o token.
        return ResponseEntity.noContent().build();
    }
}
