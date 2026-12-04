package br.com.gestao_documentacao.docs;

import br.com.gestao_documentacao.dto.documentoTecnico.DocumentoTecnicoRequestDTO;
import br.com.gestao_documentacao.dto.produto.ProdutoRequestDTO;
import br.com.gestao_documentacao.dto.produto.ProdutoResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Produtos")
public interface ProdutoControllerDoc {

    @Operation(
            summary = "Cadastra um novo Produto",
            description = "Cria um novo Produto no sistema"
    )

    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Produto cadastrado com sucesso",
                            content = @Content(schema = @Schema(implementation = ProdutoResponseDTO.class))
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Erro de Requisição",
                            content = @Content
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não cadastrado",
                            content = @Content
                    )
            }
    )
    ResponseEntity<ProdutoResponseDTO> cadastrar(ProdutoRequestDTO dto);

    @Operation(
        summary = "Vincula um documento à um produto",
        description = "Faz a vinculação do produto pelo número de Série do produto"
    )

    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Documento vinculado com sucesso",
                            content = @Content(schema = @Schema(implementation = ProdutoResponseDTO.class))
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Erro de Requisição",
                            content = @Content
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Documento não vinculado",
                            content = @Content
                    )
            }
    )
    ResponseEntity<ProdutoResponseDTO> vincularDocumento(String numeroSerie, DocumentoTecnicoRequestDTO dto);

    @Operation(
            summary = "Busca pelo número de Série",
            description = "Faz a busca de um produto pelo número se Série dele"
    )

    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Produto encontrado com sucesso",
                            content = @Content(schema = @Schema(implementation = ProdutoResponseDTO.class))
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Erro de Requisição",
                            content = @Content
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não encontrado",
                            content = @Content
                    )
            }
    )
    ResponseEntity<ProdutoResponseDTO> buscarPeloNumeroSerie(String numeroSerie);

    @Operation(
            summary = "Atualiza um produto por completo",
            description = "Faz a atualização de um produto completo, fazendo a busca pelo número de Série dele"
    )

    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Produto atualizado com sucesso",
                            content = @Content(schema = @Schema(implementation = ProdutoResponseDTO.class))
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Erro de Requisição",
                            content = @Content
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não cadastrado",
                            content = @Content
                    )
            }
    )
    ResponseEntity<ProdutoResponseDTO> atualizarProdutoCompleto(String numeroSerie, ProdutoRequestDTO dto);

    @Operation(
            summary = "Exclusão do documento",
            description = "Faz a exclusão do documento vinculado ao produto"
    )

    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "204",
                            description = "Produto deletado com sucesso",
                            content = @Content(schema = @Schema(implementation = ProdutoResponseDTO.class))
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Erro de Requisição",
                            content = @Content
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Produto não cadastrado",
                            content = @Content
                    )
            }
    )
    ResponseEntity<Void> excluirDocumento(String numeroSerie, Long documentoId);

}