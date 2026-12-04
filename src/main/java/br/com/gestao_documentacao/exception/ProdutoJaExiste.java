package br.com.gestao_documentacao.exception;

public class ProdutoJaExiste extends RuntimeException {
    public ProdutoJaExiste(String message) {
        super(message);
    }
}
