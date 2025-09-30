package com.example.demo.exceptions;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class ApplicationExceptionHandler {

    // Trata 404 Not Found
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ErroDetalhes> resourceNotFoundHandler(RecursoNaoEncontradoException ex, WebRequest request) {
        ErroDetalhes detalhes = new ErroDetalhes(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                request.getDescription(false));
        return new ResponseEntity<>(detalhes, HttpStatus.NOT_FOUND);
    }

    // Trata 400 Bad Request
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErroDetalhes> illegalArgumentHandler(IllegalArgumentException ex, WebRequest request) {
        ErroDetalhes detalhes = new ErroDetalhes(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                request.getDescription(false));
        return new ResponseEntity<>(detalhes, HttpStatus.BAD_REQUEST);
    }

    // Trata problemas com o ID com 400 Bad Request
    @ExceptionHandler(IdComProblemaException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErroDetalhes> idComProblemaHandler(IdComProblemaException ex, WebRequest request) {
        ErroDetalhes detalhes = new ErroDetalhes(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage(),
                request.getDescription(false));
        return new ResponseEntity<>(detalhes, HttpStatus.BAD_REQUEST);
    }

    // Trata 409 Conflict
    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<ErroDetalhes> illegalStateHandler(IllegalStateException ex, WebRequest request) {
        ErroDetalhes detalhes = new ErroDetalhes(
                HttpStatus.CONFLICT.value(),
                ex.getMessage(),
                request.getDescription(false));
        return new ResponseEntity<>(detalhes, HttpStatus.CONFLICT);
    }

    // Trata erros de validade com código 400 Bad Request
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ErroDetalhes> lidarComArgumentoInvalido(MethodArgumentNotValidException ex,
            WebRequest request) {
        // Coleta as mensagens de erro de todos os campos inválidos
        String mensagensDeErro = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ErroDetalhes detalhes = new ErroDetalhes(
                HttpStatus.BAD_REQUEST.value(),
                "Validação de campo falhou: " + mensagensDeErro,
                request.getDescription(false));
        return new ResponseEntity<>(detalhes, HttpStatus.BAD_REQUEST);
    }

      // Trata ObjectOptimisticLockingFailureException (409 Conflict)
    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<ErroDetalhes> lidarComConflitoDeVersao(ObjectOptimisticLockingFailureException ex, WebRequest request) {
        String mensagemDeErro = "O recurso que você está tentando atualizar foi modificado por outro usuário. Por favor, recarregue os dados e tente novamente.";
        
        ErroDetalhes detalhes = new ErroDetalhes(
            HttpStatus.CONFLICT.value(),
            mensagemDeErro,
            request.getDescription(false)
        );
        return new ResponseEntity<>(detalhes, HttpStatus.CONFLICT);
    }
}
