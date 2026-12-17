package com.gorayb.hexagonal.application.adapters.in.controller;

import com.gorayb.hexagonal.application.adapters.out.client.consultaOperador;
import com.gorayb.hexagonal.application.adapters.out.repository.atualizaContasAlteradasMongo;
import com.gorayb.hexagonal.application.core.domain.ContaCorrente;
import com.gorayb.hexagonal.application.core.usecase.Transferencia;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/transferencias")
public class TransferenciaController {

    @PostMapping("/transferir")
    public ResponseEntity<String> transferir(
            @Parameter(example="123")
            @RequestParam String operadorId,
            @Parameter(example="50")
            @RequestParam BigDecimal valor,
            @Parameter(example="12-34")
            @RequestParam String contaDebito,
            @Parameter(example="Elder")
            @RequestParam String nomeDebito,
            @Parameter(example="300.00")
            @RequestParam String saldoDebito,
            @Parameter(example="56-78")
            @RequestParam String contaCredito,
            @Parameter(example="Gorayb")
            @RequestParam String nomeCredito,
            @Parameter(example="400.00")
            @RequestParam String saldoCredito
            ) {
        BigDecimal saldoContaDebito = new BigDecimal(saldoDebito);
        BigDecimal saldoContaCredito = new BigDecimal(saldoCredito);
        ContaCorrente ccDebito = new ContaCorrente(1,contaDebito, nomeDebito, saldoContaDebito);
        ContaCorrente ccCredito = new ContaCorrente(2,contaCredito, nomeCredito, saldoContaCredito);
        consultaOperador consultaOp = new consultaOperador();
        atualizaContasAlteradasMongo atualizaMG = new atualizaContasAlteradasMongo();
        Transferencia trans = new Transferencia(consultaOp, atualizaMG, operadorId,valor,ccCredito, ccDebito);
        return ResponseEntity.ok(
                "Solicitação de transferência processada.\n\n"
                        + "Conta Crédito:\n"
                        + ccCredito.toString()
                        + "\n\nConta Débito:\n"
                        + ccDebito.toString()
        );
    }
}