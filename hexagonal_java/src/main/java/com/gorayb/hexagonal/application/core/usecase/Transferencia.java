package com.gorayb.hexagonal.application.core.usecase;

import java.math.BigDecimal;
import com.gorayb.hexagonal.application.core.domain.ContaCorrente;
import com.gorayb.hexagonal.application.ports.out.AtualizaContasAlteradasnoBancoPort;
import com.gorayb.hexagonal.application.ports.out.ConsultaMicroservicoValidandoOperadorPort;
import org.mapstruct.Named;

import static com.gorayb.hexagonal.application.core.domain.MensagensErro.obrigatorio;
import static com.gorayb.hexagonal.application.core.domain.MensagensErro.naoautorizado;
import static java.util.Objects.isNull;

@Named("Transferencia")
public class Transferencia {
    private final ConsultaMicroservicoValidandoOperadorPort consultaMicroservicoValidandoOperador;
    private final AtualizaContasAlteradasnoBancoPort atualizaContasAlteradasnoBanco;
    public Transferencia(
            ConsultaMicroservicoValidandoOperadorPort consultaMicroservicoValidandoOperador,
            AtualizaContasAlteradasnoBancoPort atualizaContasAlteradasnoBanco,
            String operadorId, BigDecimal valor,
            ContaCorrente conta_credito,
            ContaCorrente conta_debito) {
        this.consultaMicroservicoValidandoOperador = consultaMicroservicoValidandoOperador;
        this.atualizaContasAlteradasnoBanco = atualizaContasAlteradasnoBanco;
        boolean operadorValido = consultaMicroservicoValidandoOperador.valida_operador(operadorId);
        if (!operadorValido){
            naoautorizado();
        }
        if (isNull(valor)){
            obrigatorio("valor da transferencia");
        }
        if (isNull(conta_credito)){
            obrigatorio("Conta Crédito");
        }
        if (isNull(conta_debito)){
            obrigatorio("Conta Débito");
        }
        conta_credito.creditar(valor);
        conta_debito.debitar(valor);
        atualizaContasAlteradasnoBanco.atualizaconta(conta_credito);
        atualizaContasAlteradasnoBanco.atualizaconta(conta_debito);
    }
}
