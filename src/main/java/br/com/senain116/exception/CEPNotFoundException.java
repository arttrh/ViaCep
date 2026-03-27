package br.com.senain116.exception;

public class CEPNotFoundException extends RuntimeException {
    public CEPNotFoundException(String message) {
        super(message);
    }
    public CEPNotFoundException(String message, Throwable cause){
        super(message,cause);
    }
}
