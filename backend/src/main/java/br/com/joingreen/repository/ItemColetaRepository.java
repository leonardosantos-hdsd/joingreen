package br.com.joingreen.repository;

import br.com.joingreen.entity.ItemColeta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemColetaRepository extends JpaRepository<ItemColeta, Long> {

    // Itens de uma solicitação específica
    List<ItemColeta> findBySolicitacao_Id(Long solicitacaoId);
}
