package peloi.lucas.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import peloi.lucas.exception.*;
import peloi.lucas.service.ContaService;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContaTest {
    private ContaPoupanca conta01;
    private Conta conta02;

    @BeforeEach
    void prepararConta(){
        Cliente cliente01 = new Cliente(1,"Lucas","11111111111", "44999999999");
        conta01 = ContaService.criarContaPoupanca(cliente01);
        Cliente cliente02 = new Cliente(1,"Peloi","22222222222", "44988888888");
        conta02 = ContaService.criarContaPoupanca(cliente02);
    }

    @Test
    void naoDeveAceitarDepositoZerado(){
        assertThrows(ValorInvalidoException.class, () -> conta01.depositar(BigDecimal.ZERO));
    }

    @Test
    void naoDeveAceitarDepositoNegativo(){
        assertThrows(ValorInvalidoException.class, () -> conta01.depositar(new BigDecimal("-1")));
    }

    @Test
    void naoDevePermitirSacarSaldoInsuficiente(){
        assertThrows(SaldoInsuficienteException.class, () -> conta01.sacar(BigDecimal.ONE));
    }

    @Test
    void naoDeveAlterarSaldoQuandoTransferenciaInvalida(){
        BigDecimal saldoInicial = conta01.consultarSaldo();

        assertThrows(
                ContaDestinoInvalidaException.class,
                () -> conta01.transferir(conta01, BigDecimal.ONE)
        );

        assertEquals(
                saldoInicial,
                conta01.consultarSaldo()
        );

        assertEquals(
                BigDecimal.ZERO,
                conta02.consultarSaldo()
        );
    }

    @Test
    void naoDevePermitirTransferirParaPropriaConta(){
        assertThrows(ContaDestinoInvalidaException.class, () -> conta01.transferir(conta01,BigDecimal.ONE));
    }

    @Test
    void naoDevePermitirTransferirParaNull(){
        assertThrows(ContaDestinoInvalidaException.class, () -> conta01.transferir(null,BigDecimal.ONE));
    }

    @Test
    void deveTransferirValorEntreContas(){
        conta01.depositar(new BigDecimal("1000"));

        conta01.transferir(conta02, new BigDecimal("250.50"));

        assertEquals(
                new BigDecimal("749.50"),
                conta01.consultarSaldo()
        );

        assertEquals(
                new BigDecimal("250.50"),
                conta02.consultarSaldo()
        );
    }

    @Test
    void devePermitirEncerrarContaSaldoZerado(){
        conta01.encerrar();
        assertEquals(
                StatusConta.ENCERRADA,
                conta01.getStatus()
        );
    }

    @Test
    void NaoDeveEncerrarContaComSaldo(){
        conta01.depositar(new BigDecimal("1000"));

        assertThrows(
                ContaEncerramentoComSaldoException.class,
                () -> conta01.encerrar()
        );
    }

    @Test
    void NaoDevePermitirRealizarDepositoContaEncerrada(){
        conta01.encerrar();
        assertThrows(
                ContaEncerradaOperacaoIndisponivelException.class,
                () -> conta01.depositar(new BigDecimal("1000"))
        );
    }

    @Test
    void NaoDevePermitirRealizarSaqueContaEncerrada(){
        conta01.encerrar();
        assertThrows(
                ContaEncerradaOperacaoIndisponivelException.class,
                () -> conta01.sacar(new BigDecimal("1000"))
        );
    }

    @Test
    void NaoDevePermitirRealizarTransferenciaContaEncerrada(){
        conta01.encerrar();
        assertThrows(
                ContaEncerradaOperacaoIndisponivelException.class,
                () -> conta01.transferir(conta02, new BigDecimal("1000"))
        );
    }

    @Test
    void NaoDevePermitirRealizarAplicarRendimentoContaEncerrada(){
        conta01.encerrar();
        assertThrows(
                ContaEncerradaOperacaoIndisponivelException.class,
                () -> conta01.aplicarRendimento(new BigDecimal("1000"))
        );
    }


}
