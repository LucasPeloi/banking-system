package peloi.lucas.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContaCorrenteTest {

    @Test
    void deveDepositarValorNaConta() {
        Cliente cliente = new Cliente(1,"Lucas","11111111111", "44999999999");
        ContaCorrente conta = new ContaCorrente(cliente);

        conta.depositar(new BigDecimal("100"));

        assertEquals(new BigDecimal("100"),conta.consultarSaldo());
    }

    @Test
    void deveDescontarTarifaAoSacar() {
        Cliente cliente = new Cliente(1,"Lucas","11111111111", "44999999999");
        ContaCorrente conta = new ContaCorrente(cliente);
        conta.depositar(new BigDecimal("1000"));

        conta.sacar(new BigDecimal("100"));

        assertEquals(new BigDecimal("895.0"), conta.consultarSaldo());

    }

    @Test
    void naoDevePermitirSaqueMaiorQueSaldo(){

        Cliente cliente = new Cliente(
                1,
                "Lucas",
                "11111111111",
                "44999999999"
        );

        ContaCorrente conta = new ContaCorrente(cliente);

        conta.depositar(new BigDecimal("500"));


        assertThrows(
                IllegalArgumentException.class, () -> conta.sacar(new BigDecimal("600"))
        );
    }
}
