package com.gorayb.hexagonal.application.ports.out;

import com.gorayb.hexagonal.application.core.domain.ContaCorrente;

public interface ConsultaMicroservicoValidandoOperadorPort {
    boolean valida_operador(String operadorId);
}
