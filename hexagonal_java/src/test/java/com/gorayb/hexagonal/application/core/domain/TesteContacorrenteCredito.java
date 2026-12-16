package com.gorayb.hexagonal.application.core.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

@DisplayName("Teste regra de credito em conta corrente")
public class TesteContacorrenteCredito {
    BigDecimal cem = new BigDecimal(100);
    ContaCorrente contaValida;
    @BeforeEach
    void preparar(){
        contaValida = new ContaCorrente(1,"1.2.3-4", "Elder", cem);
    }

    @Test
    @DisplayName("Teste o valor do crédito nulo")
    void teste1(){

        try{
            contaValida.creditar(null);
            fail("valor do crédito nulo como obrigatório");
        }catch(ContaException e){
            assertEquals(e.getMessage(), "Valor do crédito é obrigatório");
        }
    }

    @Test
    @DisplayName("Teste o valor do crédito negativo")
    void teste2(){

        try{
            contaValida.creditar(new BigDecimal(-10));
            fail("valor do crédito nulo como obrigatório");
        }catch(ContaException e){
            assertEquals(e.getMessage(), "Valor do crédito é obrigatório");
        }
    }

    @Test
    @DisplayName("Teste o valor do crédito zero")
    void teste3(){

        try{
            contaValida.creditar(new BigDecimal(0));
            fail("valor do crédito nulo como obrigatório");
        }catch(ContaException e){
            assertEquals(e.getMessage(), "Valor do crédito é obrigatório");
        }
    }

    @Test
    @DisplayName("Teste o valor do crédito real")
    void teste4(){

        try{
            contaValida.creditar(BigDecimal.ONE);
            var saldoFinal = cem.add(BigDecimal.ONE);
            assertEquals(contaValida.getSaldo(), saldoFinal,"Valor deve ser igual");

        }catch(ContaException e){
           fail("Valores não conferem");
        }
    }

}
