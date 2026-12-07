package br.com.api_gestao_cursos.exception;

public class RecursoInexistenteException extends RuntimeException {
    public RecursoInexistenteException(String message) {
        super(message);
    }
}
