package com.empresa.gestaoferias.exception;

public class ApplicationException extends RuntimeException{
    public ApplicationException(String mensagem){
        super(mensagem);
    }
}
