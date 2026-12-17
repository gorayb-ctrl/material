package com.gorayb.hexagonal.application.core.domain;

public class ContaException extends RuntimeException{
    public ContaException(String mensagem){
        super(mensagem);
    }
}
