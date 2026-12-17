package com.gorayb.hexagonal.application.core.domain;


import java.math.BigDecimal;

import static com.gorayb.hexagonal.application.core.domain.MensagensErro.obrigatorio;
import static com.gorayb.hexagonal.application.core.domain.MensagensErro.saldoinsuficiente;
import static java.util.Objects.isNull;

public class ContaCorrente {
    private int id;
    private String numero_conta;
    private String nome_cliente;
    private BigDecimal saldo;

    public ContaCorrente(int id, String numero_conta, String nome_cliente, BigDecimal saldo) {
        this.id = id;
        this.numero_conta = numero_conta;
        this.nome_cliente = nome_cliente;
        this.saldo = saldo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumero_conta() {
        return numero_conta;
    }

    public void setNumero_conta(String numero_conta) {
        this.numero_conta = numero_conta;
    }

    public String getNome_cliente() {
        return nome_cliente;
    }

    public void setNome_cliente(String nome_cliente) {
        this.nome_cliente = nome_cliente;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "ContaCorrente{" +
                "id=" + id +
                ", numero_conta='" + numero_conta + '\'' +
                ", nome_cliente='" + nome_cliente + '\'' +
                ", saldo=" + saldo +
                '}';
    }

    public void creditar (BigDecimal valor){
        if (isNull(valor)){
            obrigatorio("Valor do crédito");
        }
        if (valor.compareTo(BigDecimal.ZERO) <= 0){
            obrigatorio("Valor do crédito");
        }
            saldo = saldo.add(valor);
    }
    public void debitar (BigDecimal valor){
        if (isNull(valor)){
            obrigatorio("Valor do débito");
        }
        if (valor.compareTo(BigDecimal.ZERO) <= 0){
            obrigatorio("Valor do débito");
        }
        if (valor.compareTo(saldo) > 0){
            saldoinsuficiente();
        }
        saldo = saldo.subtract(valor);
    }
}