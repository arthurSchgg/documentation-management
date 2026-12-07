package br.com.gestao_documentacao.exception.handler;

import br.com.gestao_documentacao.dto.erro.ErroPadrao;
import br.com.gestao_documentacao.exception.DocumentoJaExiste;
import br.com.gestao_documentacao.exception.DocumentoNaoEncontrado;
import br.com.gestao_documentacao.exception.ProdutoJaExiste;
import br.com.gestao_documentacao.exception.ProdutoNaoEncontrado;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DocumentoJaExiste.class)
    public ResponseEntity<ErroPadrao> handleAlreadyExists(DocumentoJaExiste ex) {
        ErroPadrao erro = new ErroPadrao(
                HttpStatus.CONFLICT.value(),
                "Esse documento já existe no sistema",
                System.currentTimeMillis()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    @ExceptionHandler(DocumentoNaoEncontrado.class)
    public ResponseEntity<ErroPadrao> handleNotFound(DocumentoNaoEncontrado ex){
        ErroPadrao erro = new ErroPadrao(
                HttpStatus.NOT_FOUND.value(),
                "Documento não encontrado",
                System.currentTimeMillis()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(ProdutoJaExiste.class)
    public ResponseEntity<ErroPadrao> handleAlreadyExists(ProdutoJaExiste ex) {
        ErroPadrao erro = new ErroPadrao(
                HttpStatus.CONFLICT.value(),
                "Esse produto já existe no sistema",
                System.currentTimeMillis()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    @ExceptionHandler(ProdutoNaoEncontrado.class)
    public ResponseEntity<ErroPadrao> handleNotFound(ProdutoNaoEncontrado ex){
        ErroPadrao erro = new ErroPadrao(
                HttpStatus.NOT_FOUND.value(),
                "Produto não encontrado",
                System.currentTimeMillis()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }
}