package br.com.gestao_documentacao.repository;

import br.com.gestao_documentacao.entity.DocumentoTecnico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface DocumentoTecnicoRepository extends JpaRepository<DocumentoTecnico, Long> {

    Optional<DocumentoTecnico> findByIdAndProdutoNumeroSerie(Long id, String numeroSerie);

    boolean existsByProdutoNumeroSerieAndTipoAndTituloAndVersao(String numeroSerie, String tipo, String titulo, String versao);

}