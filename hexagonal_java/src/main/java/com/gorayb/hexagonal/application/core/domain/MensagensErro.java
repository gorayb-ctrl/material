package com.gorayb.hexagonal.application.core.domain;

public class MensagensErro {

    public static void obrigatorio(String nome){
        throw new ContaException(nome + " é obrigatório");
    }

    public static void saldoinsuficiente(){
        throw new ContaException(" saldo insuficiente");
    }
    public static void naoautorizado(){
        throw new ContaException(" operador não autorizado");
    }
}
