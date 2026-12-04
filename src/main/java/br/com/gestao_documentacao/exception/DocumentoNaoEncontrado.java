package br.com.gestao_documentacao.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class DocumentoNaoEncontrado extends RuntimeException {
    public DocumentoNaoEncontrado(String message) {
        super(message);
    }
}
