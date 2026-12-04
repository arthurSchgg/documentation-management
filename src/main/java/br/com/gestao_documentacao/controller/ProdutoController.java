package br.com.gestao_documentacao.controller;

import br.com.gestao_documentacao.docs.ProdutoControllerDoc;
import br.com.gestao_documentacao.dto.documentoTecnico.DocumentoTecnicoRequestDTO;
import br.com.gestao_documentacao.dto.produto.ProdutoRequestDTO;
import br.com.gestao_documentacao.dto.produto.ProdutoResponseDTO;
import br.com.gestao_documentacao.entity.DocumentoTecnico;
import br.com.gestao_documentacao.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/produtos")
public class ProdutoController implements ProdutoControllerDoc {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @Override
    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> cadastrar(@Valid @RequestBody ProdutoRequestDTO dto) {

        ProdutoResponseDTO newProduto = service.cadastrar(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{numeroSerie}")
                .buildAndExpand(newProduto.numeroSerie())
                .toUri();

        return ResponseEntity.created(uri).body(newProduto);
    }

    @Override
    @PostMapping("/{numeroSerie}/documentos")
    public ResponseEntity<ProdutoResponseDTO> vincularDocumento(@PathVariable String numeroSerie, @RequestBody @Valid DocumentoTecnicoRequestDTO dto) {

        ProdutoResponseDTO produto = service.vincularDocumento(numeroSerie, dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .build()
                .toUri();

        return ResponseEntity.created(uri).body(produto);
    }

    @Override
    @GetMapping("/{numeroSerie}")
    public ResponseEntity<ProdutoResponseDTO> buscarPeloNumeroSerie(@Valid @PathVariable String numeroSerie) {

        return ResponseEntity.ok(service.buscarPeloNumeroSerie(numeroSerie));

    }

    @Override
    @PutMapping("/{numeroSerie}")
    public ResponseEntity<ProdutoResponseDTO> atualizarProdutoCompleto(@Valid @PathVariable String numeroSerie, @RequestBody ProdutoRequestDTO dto) {

        return ResponseEntity.ok(service.atualizarProdutoCompleto(numeroSerie, dto));

    }

    @Override
    @DeleteMapping("/{numeroSerie}/documentos/{documentoId}")
    public ResponseEntity<Void> excluirDocumento(@PathVariable String numeroSerie, @PathVariable Long documentoId) {

        service.excluirDocumento(numeroSerie, documentoId);

        return ResponseEntity.noContent().build();
    }
}