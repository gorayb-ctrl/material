package com.gorayb.hexagonal.application.ports.out;

import com.gorayb.hexagonal.application.core.domain.ContaCorrente;

public interface AtualizaContasAlteradasnoBancoPort {
    boolean atualizaconta(ContaCorrente conta);
}
