package br.com.joingreen.seed;

import br.com.joingreen.entity.Endereco;
import br.com.joingreen.entity.Perfil;
import br.com.joingreen.entity.Usuario;
import br.com.joingreen.repository.EnderecoRepository;
import br.com.joingreen.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final UsuarioRepository usuarioRepository;
    private final EnderecoRepository enderecoRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UsuarioRepository usuarioRepository,
                      EnderecoRepository enderecoRepository,
                      PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.enderecoRepository = enderecoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Verifica se já existem coletores
        List<Usuario> coletoresExistentes = usuarioRepository.findByPerfil(Perfil.COLETOR);

        if (!coletoresExistentes.isEmpty()) {
            log.info("Coletores já existentes encontrados ({}). Seed não será executado.", coletoresExistentes.size());
            return;
        }

        log.info("Nenhum coletor encontrado. Criando coletores padrão...");

        criarColetor(
                "coletor1",
                "Coletor@123",  // senha padrão 1
                "Coletor 1 JoinGreen"
        );

        criarColetor(
                "coletor2",
                "Coletor@123",  // senha padrão 2
                "Coletor 2 JoinGreen"
        );

        criarColetor(
                "coletor3",
                "Coletor@123",  // senha padrão 3
                "Coletor 3 JoinGreen"
        );

        log.info("Seed de coletores concluído.");
    }

    private void criarColetor(String nomeDeUsuario, String senhaPlano, String logradouro) {
        // Endereço básico válido (pode ser genérico, só precisa ser consistente com as constraints)
        Endereco endereco = new Endereco();
        endereco.setCep("89200000");
        endereco.setLogradouro(logradouro);
        endereco.setNumero("100");
        endereco.setComplemento(null);
        endereco.setBairro("Centro");
        endereco.setCidade("Joinville");
        endereco.setEstado("SC");
        endereco.setLatitude(new BigDecimal("0.00000"));
        endereco.setLongitude(new BigDecimal("0.00000"));

        enderecoRepository.save(endereco);

        Usuario coletor = new Usuario();
        coletor.setNomeDeUsuario(nomeDeUsuario);
        coletor.setSenha(passwordEncoder.encode(senhaPlano));
        coletor.setPerfil(Perfil.COLETOR);
        coletor.setEndereco(endereco);

        usuarioRepository.save(coletor);

        log.info("Coletor criado: {} (senha padrão configurada)", nomeDeUsuario);
    }
}
