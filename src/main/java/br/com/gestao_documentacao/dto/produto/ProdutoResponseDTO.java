package br.com.gestao_documentacao.dto.produto;

import br.com.gestao_documentacao.entity.Certificado;
import br.com.gestao_documentacao.entity.DocumentoTecnico;

import java.time.LocalDate;
import java.util.Set;

/**
 * Classe para mapear as respostas do Produto
 * @param id Identificador único do produto
 * @param numeroSerie do produto
 * @param modelo do produto
 * @param linhaProducao do produto
 * @param documentoTecnicos relacionados ao produto
 * @param certificados relacionados ao produto
 */
public record ProdutoResponseDTO (

        Long id,

        String numeroSerie,

        String modelo,

        String linhaProducao,

        LocalDate dataFabricacao,

        Set<DocumentoTecnico> documentoTecnicos,

        Set<Certificado> certificados

) {
}
