package br.com.gestao_documentacao.dto.produto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

/**
 * Classe para mapear as requisições do Produto
 * @param numeroSerie do produto
 * @param modelo do produto
 * @param linhaProducao do produto
 */
public record ProdutoRequestDTO(

        @Schema(
                description = "Número de série do produto",
                example = "2321321321"
        )
        String numeroSerie,

        @Schema(
                description = "Modelo do produto",
                example = "Peça"
        )
        String modelo,

        @Schema(
                description = "Linha de produção do produto",
                example = "Eletrônicos"
        )
        String linhaProducao,

        @Schema(
                description = "Data de fabricação do produto",
                example = "2026-12-03"
        )
        LocalDate dataFabricacao

) {
}
