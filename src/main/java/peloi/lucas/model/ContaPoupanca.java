package peloi.lucas.model;

import peloi.lucas.exception.ContaEncerradaOperacaoIndisponivelException;

import java.math.BigDecimal;

public class ContaPoupanca extends Conta{

    public ContaPoupanca(int numero, Cliente cliente) {
        super(numero, cliente);
    }

    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }

    public void aplicarRendimento(BigDecimal percentual){
        if(percentual.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Percentual de rendimento inválido");
        }

        BigDecimal rendimento = consultarSaldo().multiply(percentual);
        this.depositar(rendimento);
    }

}
