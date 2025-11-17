package br.com.joingreen.repository;

import br.com.joingreen.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

import br.com.joingreen.entity.Perfil;
import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByNomeDeUsuario(String nomeDeUsuario);

    boolean existsByNomeDeUsuario(String nomeDeUsuario);

    List<Usuario> findByPerfil(Perfil perfil);

}
