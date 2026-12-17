package com.gorayb.hexagonal.application.adapters.out.repository;

import com.gorayb.hexagonal.application.core.domain.ContaCorrente;
import com.gorayb.hexagonal.application.ports.out.AtualizaContasAlteradasnoBancoPort;

import java.io.Console;

public class atualizaContasAlteradasMongo implements AtualizaContasAlteradasnoBancoPort{
    @Override
    public void atualizaconta(ContaCorrente conta) {
        System.out.println("Nome Cliente: " + conta.getNome_cliente());
        System.out.println("Numero da Conta: " + conta.getNumero_conta());
        System.out.println("Saldo: " + conta.getSaldo());
    }
}
