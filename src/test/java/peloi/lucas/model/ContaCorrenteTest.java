package peloi.lucas.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import peloi.lucas.exception.SaldoInsuficienteException;
import peloi.lucas.service.ContaService;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContaCorrenteTest {
    private ContaCorrente conta;

    @BeforeEach
    void prepararConta(){

        Cliente cliente = new Cliente(
                1,
                "Lucas",
                "11111111111",
                "44999999999"
        );

        conta = ContaService.criarContaCorrente(cliente);
    }

    @Test
    void deveDepositarValorNaConta() {

        conta.depositar(new BigDecimal("100"));

        assertEquals(new BigDecimal("100"),conta.consultarSaldo());
    }

    @Test
    void deveDescontarTarifaAoSacar() {
        conta.depositar(new BigDecimal("1000"));

        conta.sacar(new BigDecimal("100"));

        assertEquals(new BigDecimal("895.0"), conta.consultarSaldo());

    }

    @Test
    void naoDevePermitirSaqueMaiorQueSaldo(){

        conta.depositar(new BigDecimal("500"));


        assertThrows(
                SaldoInsuficienteException.class, () -> conta.sacar(new BigDecimal("600"))
        );
    }
}
