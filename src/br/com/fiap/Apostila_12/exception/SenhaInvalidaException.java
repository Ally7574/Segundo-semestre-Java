package br.com.fiap.Apostila_12.exception;

//uma exceção é uma classe filha de Exception ou RuntimeException
public class SenhaInvalidaException extends RuntimeException {
    public SenhaInvalidaException(String message){
        super(message);
    }
}

