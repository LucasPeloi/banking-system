package peloi.lucas.model;

import peloi.lucas.exception.ContaDestinoInvalidaException;
import peloi.lucas.exception.SaldoInsuficienteException;
import peloi.lucas.exception.ValorInvalidoException;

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

    public Conta(int numero, Cliente cliente) {
        this.numero = numero;
        this.saldo = BigDecimal.ZERO;
        this.cliente = cliente;
        historico = new ArrayList<>();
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
        this.debitar(valor);
        historico.add(new Movimentacao(TipoMovimentacao.SAQUE, valor, LocalDateTime.now()));
    }

    public void transferir(Conta destino, BigDecimal valor) {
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
}
