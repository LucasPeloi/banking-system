package peloi.lucas.model;

import java.math.BigDecimal;

public abstract class Conta {
    private int numero;
    private String agencia;
    private BigDecimal saldo;
    private Cliente cliente;

    public Conta(Cliente cliente) {
        this.saldo = new BigDecimal(0.00);
        this.cliente = cliente;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public BigDecimal consultarSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void depositar(BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero");
        }
        this.saldo = this.saldo.add(valor);

    }

    public void sacar(BigDecimal valor) {
        this.debitar(valor);
    }

    public void transferir(Conta destino, BigDecimal valor) {
        if (destino == null || destino == this) {
            throw new IllegalArgumentException("Conta de destino inválida");
        }
        this.debitar(valor);
        destino.depositar(valor);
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
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero");
        }
        if (valor.compareTo(this.saldo) > 0) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        this.saldo = this.saldo.subtract(valor);
    }

    public abstract String getTipoConta();
}
