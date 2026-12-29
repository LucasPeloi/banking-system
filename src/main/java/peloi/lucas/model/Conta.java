package peloi.lucas.model;

import peloi.lucas.exception.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Conta {
    private final int numero;
    private String agencia;
    private BigDecimal saldo;
    private Cliente cliente;
    private List<Movimentacao> historico;
    private StatusConta status;

    public Conta(int numero, Cliente cliente) {
        this.numero = numero;
        this.saldo = BigDecimal.ZERO;
        this.cliente = cliente;
        historico = new ArrayList<>();
        this.status = StatusConta.ATIVA;
    }

    public int getNumero() {
        return numero;
    }

    public String getAgencia() {
        return agencia;
    }

    public List<Movimentacao> getHistorico() {
        return List.copyOf(historico);
    }

    public BigDecimal consultarSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void depositar(BigDecimal valor) {
        validarContaAtiva(TipoMovimentacao.DEPOSITO);

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValorInvalidoException();
        }
        this.saldo = this.saldo.add(valor);
        historico.add(new Movimentacao(TipoMovimentacao.DEPOSITO, valor, LocalDateTime.now()));
    }
    public void depositar(BigDecimal valor, Conta origem) {

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValorInvalidoException();
        }
        this.saldo = this.saldo.add(valor);
        historico.add(new Movimentacao(TipoMovimentacao.TRANSFERENCIA, valor, LocalDateTime.now(), origem, this));
    }

    public void sacar(BigDecimal valor) {
        validarContaAtiva(TipoMovimentacao.SAQUE);

        this.debitar(valor);
        historico.add(new Movimentacao(TipoMovimentacao.SAQUE, valor, LocalDateTime.now()));
    }

    public void transferir(Conta destino, BigDecimal valor) {
        validarContaAtiva(TipoMovimentacao.TRANSFERENCIA);

        if (destino == null || destino == this) {
            throw new ContaDestinoInvalidaException();
        }
        this.debitar(valor);
        destino.depositar(valor, this);
        historico.add(new Movimentacao(TipoMovimentacao.TRANSFERENCIA, valor, LocalDateTime.now(), this, destino));
    }

    public void imprimirExtrato() {
        System.out.println("\n=============================");
        System.out.println("Peloi Bank");
        System.out.println("=============================");
        System.out.printf("Cliente:     %s%n", this.cliente.getNome());
        System.out.printf("Agência:     %s%n", this.agencia);
        System.out.printf("Conta:       %s%n", this.numero);
        System.out.printf("Tipo:       %s%n", this.getTipoConta());
        System.out.printf("Saldo Atual: R$ %.2f%n", this.saldo);
        System.out.println("=============================\n");

    }

    protected void debitar(BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero");
        }
        if (valor.compareTo(this.saldo) > 0) {
            throw new SaldoInsuficienteException();
        }
        this.saldo = this.saldo.subtract(valor);
    }

    public abstract String getTipoConta();

    public BigDecimal getSaldo() {
        return saldo;
    }

    public StatusConta getStatus() {
        return status;
    }

    public void encerrar() {
        if (this.saldo.compareTo(BigDecimal.ZERO) != 0)
            throw new ContaEncerramentoComSaldoException();
        this.status = StatusConta.ENCERRADA;
    }

    private void validarContaAtiva(TipoMovimentacao tipo) {
        if (status != StatusConta.ATIVA) {
            throw new ContaEncerradaOperacaoIndisponivelException(tipo);
        }
    }
}
