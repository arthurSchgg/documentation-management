package br.com.gestao_documentacao.service;

import br.com.gestao_documentacao.dto.documentoTecnico.DocumentoTecnicoRequestDTO;
import br.com.gestao_documentacao.dto.produto.ProdutoRequestDTO;
import br.com.gestao_documentacao.dto.produto.ProdutoResponseDTO;
import br.com.gestao_documentacao.entity.DocumentoTecnico;
import br.com.gestao_documentacao.entity.Produto;
import br.com.gestao_documentacao.exception.DocumentoJaExiste;
import br.com.gestao_documentacao.exception.DocumentoNaoEncontrado;
import br.com.gestao_documentacao.exception.ProdutoJaExiste;
import br.com.gestao_documentacao.exception.ProdutoNaoEncontrado;
import br.com.gestao_documentacao.mapper.ProdutoMapper;
import br.com.gestao_documentacao.repository.DocumentoTecnicoRepository;
import br.com.gestao_documentacao.repository.ProdutoRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;
    private final DocumentoTecnicoRepository documentoTecnicoRepository;
    private final ProdutoMapper mapper;

    public ProdutoService(ProdutoRepository repository, ProdutoMapper mapper, DocumentoTecnicoRepository documentoTecnicoRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.documentoTecnicoRepository = documentoTecnicoRepository;
    }

    @Transactional
    public ProdutoResponseDTO cadastrar(ProdutoRequestDTO dto) {
        if(repository.existsByNumeroSerie(dto.numeroSerie())) {
            throw new ProdutoJaExiste(dto.numeroSerie());
        }

        Produto produto = mapper.toEntity(dto);

        return mapper.toResponseDTO(repository.save(produto));
    }

    @Transactional
    public ProdutoResponseDTO vincularDocumento(String numeroSerie, DocumentoTecnicoRequestDTO dto) {

        Produto produto = repository.findByNumeroSerie(numeroSerie)
                .orElseThrow(() -> new ProdutoNaoEncontrado("Produto não encontrado " + numeroSerie));

        if(documentoTecnicoRepository.existsByProdutoNumeroSerieAndTipoAndTituloAndVersao(numeroSerie, dto.tipo(), dto.titulo(), dto.versao())){
            throw new DocumentoJaExiste("Documento já cadastrado");
        }

        DocumentoTecnico documentoTecnico = new DocumentoTecnico();

        documentoTecnico.setTipo(dto.tipo());
        documentoTecnico.setTitulo(dto.titulo());
        documentoTecnico.setUrlArquivo(dto.urlArquivo());
        documentoTecnico.setVersao(dto.versao());

        documentoTecnico.setProduto(produto);
        produto.getDocumentoTecnicos().add(documentoTecnico);
        
        repository.save(produto);

        return mapper.toResponseDTO(produto);

    }

    @Transactional(readOnly = true)
    public ProdutoResponseDTO buscarPeloNumeroSerie(String numeroSerie) {
        return repository.findByNumeroSerie(numeroSerie)
                .map(mapper::toResponseDTO)
                .orElseThrow(() -> new ProdutoNaoEncontrado("Produto não encontrado " + numeroSerie));
    }

    @Transactional
    public ProdutoResponseDTO atualizarProdutoCompleto(String numeroSerie, ProdutoRequestDTO dto){

        Produto produto = repository.findByNumeroSerie(numeroSerie)
                .orElseThrow(() -> new ProdutoNaoEncontrado("Produto não encontrado " + numeroSerie));

        if (!produto.getNumeroSerie().equals(dto.numeroSerie())
                && repository.existsByNumeroSerie(dto.numeroSerie())) {

            throw new ProdutoJaExiste(dto.numeroSerie());
        }

        produto.setNumeroSerie(dto.numeroSerie());
        produto.setModelo(dto.modelo());
        produto.setLinhaProducao(dto.linhaProducao());
        produto.setDataFabricacao(dto.dataFabricacao());

        return mapper.toResponseDTO(repository.save(produto));

    }

    @Transactional
    public void excluirDocumento(String numeroSerie, Long documentoId) {

        Produto produto = repository.findByNumeroSerie(numeroSerie)
                .orElseThrow(() -> new ProdutoNaoEncontrado("Produto não encontrado " + documentoId));

        DocumentoTecnico documentoTecnico = documentoTecnicoRepository.findByIdAndProdutoNumeroSerie(documentoId, numeroSerie)
                .orElseThrow(() -> new DocumentoNaoEncontrado("Documento não encontrado neste produto"));


        documentoTecnicoRepository.delete(documentoTecnico);
    }
}