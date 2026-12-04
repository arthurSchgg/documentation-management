package br.com.gestao_documentacao.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DocumentoJaExiste extends RuntimeException {
    public DocumentoJaExiste(String message) {
        super(message);
    }
}
