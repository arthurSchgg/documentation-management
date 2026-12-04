package br.com.gestao_documentacao.exception;

public class DocumentoNaoEncontrado extends RuntimeException {
    public DocumentoNaoEncontrado(String message) {
        super(message);
    }
}
