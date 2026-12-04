package br.com.gestao_documentacao.dto.documentoTecnico;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Classe para mapear as requisições do DocumentoTecnico
 * @param tipo do documento técnico
 * @param titulo do documento técnico
 * @param urlArquivo do documento técnico
 * @param versao do documento técnico
 */
public record DocumentoTecnicoRequestDTO(

        @Schema(
                description = "Tipo do documento técnico",
                example = "POPs "
        )
        String tipo,

        @Schema(
                description = "Título do documento técnico",
                example = "Realização dos POPs"
        )
        String titulo,

        @Schema(
                description = "URL do arquivo do documento técnico",
                example = "urlArquivo.exemplo"
        )
        String urlArquivo,

        @Schema(
                description = "Versão do documento técnico",
                example = "3.0"
        )
        String versao

) {
}
