package com.gorayb.hexagonal.application.adapters.out.client;

import com.gorayb.hexagonal.application.ports.out.ConsultaMicroservicoValidandoOperadorPort;

public class consultaOperador implements ConsultaMicroservicoValidandoOperadorPort {
    @Override
    public boolean valida_operador(String operadorId) {
        return true;
    }
}
