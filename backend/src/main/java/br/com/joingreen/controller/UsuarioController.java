package br.com.joingreen.controller;

import br.com.joingreen.dto.UsuarioCreateDTO;
import br.com.joingreen.dto.UsuarioResponseDTO;
import br.com.joingreen.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> criarUsuario(@Valid @RequestBody UsuarioCreateDTO dto) {
        UsuarioResponseDTO response = usuarioService.criarUsuarioResidencial(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
