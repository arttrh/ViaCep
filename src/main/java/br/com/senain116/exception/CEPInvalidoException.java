package br.com.senain116.exception;

/** CEP com formato invalido -- nem chega a bater na API. */
public class CEPInvalidoException extends RuntimeException {
    public CEPInvalidoException(String message) {
        super(message);
    }
}
