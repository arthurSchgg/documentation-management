package br.com.gestao_documentacao.mapper;

import br.com.gestao_documentacao.dto.produto.ProdutoRequestDTO;
import br.com.gestao_documentacao.dto.produto.ProdutoResponseDTO;
import br.com.gestao_documentacao.entity.Produto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProdutoMapper {

    public ProdutoResponseDTO toResponseDTO(Produto produto) {
        return new ProdutoResponseDTO(
                produto.getNumeroSerie(),
                produto.getModelo(),
                produto.getLinhaProducao(),
                produto.getDataFabricacao(),
                produto.getDocumentoTecnicos(),
                produto.getCertificados()
        );
    }

    public Produto toEntity(ProdutoRequestDTO requestDTO) {
        Produto produto = new Produto();

        produto.setNumeroSerie(requestDTO.numeroSerie());
        produto.setModelo(requestDTO.modelo());
        produto.setLinhaProducao(requestDTO.linhaProducao());
        produto.setDataFabricacao(requestDTO.dataFabricacao());

        return produto;
    }

    public List<ProdutoResponseDTO> toResponseList(List<Produto> produtos){
        return produtos.stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public void updateEntity(ProdutoRequestDTO requestDTO, Produto produto) {

        produto.setNumeroSerie(requestDTO.numeroSerie());
        produto.setModelo(requestDTO.modelo());
        produto.setLinhaProducao(requestDTO.linhaProducao());
        produto.setDataFabricacao(requestDTO.dataFabricacao());

    }

}