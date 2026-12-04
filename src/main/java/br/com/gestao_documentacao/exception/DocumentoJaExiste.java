package br.com.gestao_documentacao.exception;

public class DocumentoJaExiste extends RuntimeException {
    public DocumentoJaExiste(String message) {
        super(message);
    }
}
