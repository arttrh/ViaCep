package br.com.senain116.exception;

/** Falha de rede/servidor ao consultar o ViaCEP -- diferente de "CEP nao existe". */
public class ViaCEPIndisponivelException extends RuntimeException {
    public ViaCEPIndisponivelException(String message, Throwable cause) {
        super(message, cause);
    }
}
