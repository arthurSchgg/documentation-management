package br.com.gestao_documentacao.dto.erro;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Classe para padronizar os erros
 * @param status do erro
 * @param mensagem do erro
 * @param timestamp do erro
 */
public record ErroPadrao(

        @Schema(
                description = "Status que o erro vai enviar",
                example = "409"
        )
        int status,

        @Schema(
                description = "Mensagem de erro",
                example = "Produto já existe"
        )
        String mensagem,

        @Schema(
                description = "O registro da data da mensagem do erro",
                example = "1796669820"
        )
        long timestamp

) {

}