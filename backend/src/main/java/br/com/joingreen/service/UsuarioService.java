package br.com.joingreen.service;

import br.com.joingreen.dto.EnderecoDTO;
import br.com.joingreen.dto.UsuarioCreateDTO;
import br.com.joingreen.dto.UsuarioResponseDTO;
import br.com.joingreen.entity.Endereco;
import br.com.joingreen.entity.Perfil;
import br.com.joingreen.entity.Usuario;
import br.com.joingreen.repository.EnderecoRepository;
import br.com.joingreen.repository.UsuarioRepository;
import br.com.joingreen.security.UsuarioDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.joingreen.exception.BusinessException;
import br.com.joingreen.exception.NotFoundException;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final EnderecoRepository enderecoRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository,
                          EnderecoRepository enderecoRepository,
                          PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.enderecoRepository = enderecoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UsuarioResponseDTO criarUsuarioResidencial(UsuarioCreateDTO dto) {
        // if (usuarioRepository.existsByNomeDeUsuario(dto.getNomeDeUsuario())) {
        //     throw new RuntimeException("Nome de usuário já está em uso.");
        // }

        // if (dto.getSenha() == null || dto.getSenha().length() < 10) {
        //     throw new RuntimeException("Senha deve ter pelo menos 10 caracteres.");
        // }

        if (usuarioRepository.existsByNomeDeUsuario(dto.getNomeDeUsuario())) {
            throw new BusinessException("Nome de usuário já está em uso.");
        }

        if (dto.getSenha() == null || dto.getSenha().length() < 10) {
            throw new BusinessException("Senha deve ter pelo menos 10 caracteres.");
        }

        Endereco endereco = mapToEndereco(dto.getEndereco());
        enderecoRepository.save(endereco);

        Usuario usuario = new Usuario();
        usuario.setNomeDeUsuario(dto.getNomeDeUsuario());
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        // Força perfil residencial para este fluxo de cadastro
        usuario.setPerfil(Perfil.RESIDENCIAL);
        usuario.setEndereco(endereco);

        Usuario salvo = usuarioRepository.save(usuario);
        return mapToUsuarioResponseDTO(salvo);
    }

    // Helper para obter o usuário autenticado (útil nos controllers)
    public Usuario getUsuarioLogado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UsuarioDetails usuarioDetails) {
            return usuarioDetails.getUsuario();
        }
        // throw new RuntimeException("Usuário não autenticado.");
        throw new BusinessException("Usuário não autenticado.");

    }

    // Mapeamentos internos

    private Endereco mapToEndereco(EnderecoDTO dto) {
        Endereco endereco = new Endereco();
        endereco.setCep(dto.getCep());
        endereco.setLogradouro(dto.getLogradouro());
        endereco.setNumero(dto.getNumero());
        endereco.setComplemento(dto.getComplemento());
        endereco.setBairro(dto.getBairro());
        endereco.setCidade(dto.getCidade());
        endereco.setEstado(dto.getEstado());
        endereco.setLatitude(dto.getLatitude());
        endereco.setLongitude(dto.getLongitude());
        return endereco;
    }

    private UsuarioResponseDTO mapToUsuarioResponseDTO(Usuario usuario) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(usuario.getId());
        dto.setNomeDeUsuario(usuario.getNomeDeUsuario());
        dto.setPerfil(usuario.getPerfil());

        Endereco endereco = usuario.getEndereco();
        if (endereco != null) {
            EnderecoDTO endDTO = new EnderecoDTO();
            endDTO.setId(endereco.getId());
            endDTO.setCep(endereco.getCep());
            endDTO.setLogradouro(endereco.getLogradouro());
            endDTO.setNumero(endereco.getNumero());
            endDTO.setComplemento(endereco.getComplemento());
            endDTO.setBairro(endereco.getBairro());
            endDTO.setCidade(endereco.getCidade());
            endDTO.setEstado(endereco.getEstado());
            endDTO.setLatitude(endereco.getLatitude());
            endDTO.setLongitude(endereco.getLongitude());
            dto.setEndereco(endDTO);
        }

        return dto;
    }
}
