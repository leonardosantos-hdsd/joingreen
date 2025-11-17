package br.com.joingreen.service;

import br.com.joingreen.dto.LoginRequestDTO;
import br.com.joingreen.dto.LoginResponseDTO;
import br.com.joingreen.entity.Usuario;
import br.com.joingreen.security.JwtService;
import br.com.joingreen.security.UsuarioDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Autowired
    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public LoginResponseDTO login(LoginRequestDTO dto) {
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(dto.getNomeDeUsuario(), dto.getSenha());

        Authentication authentication = authenticationManager.authenticate(authToken);

        UsuarioDetails usuarioDetails = (UsuarioDetails) authentication.getPrincipal();
        Usuario usuario = usuarioDetails.getUsuario();

        String token = jwtService.generateToken(usuario);

        return new LoginResponseDTO(
                token,
                usuario.getId(),
                usuario.getNomeDeUsuario(),
                usuario.getPerfil()
        );
    }

    // logout em JWT stateless é só o front apagar o token;
}
