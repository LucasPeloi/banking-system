package peloi.lucas.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import peloi.lucas.service.ContaService;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContaPoupancaTest {
    private ContaPoupanca conta;

    @BeforeEach
    void prepararConta(){
        Cliente cliente = new Cliente(1,"Lucas","11111111111", "44999999999");
        conta = ContaService.criarContaPoupanca(cliente);
    }

    @Test
    void deveAplicarRendimento() {

        conta.depositar(new BigDecimal("1000"));
        conta.aplicarRendimento(new BigDecimal("0.10"));

        assertEquals(new BigDecimal("1100.00"),conta.consultarSaldo());
    }

    @Test
    void naoDeveAceitarRendimentoInvalido(){
        assertThrows(IllegalArgumentException.class, () -> conta.aplicarRendimento(new BigDecimal("-0.10")));
    }
}
