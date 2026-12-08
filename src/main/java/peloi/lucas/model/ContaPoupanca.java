package peloi.lucas.model;

import java.math.BigDecimal;

public class ContaPoupanca extends Conta{

    public ContaPoupanca(Cliente cliente) {
        super(cliente);
    }

    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }

    public void aplicarRendimento(BigDecimal percentual){
        BigDecimal rendimento = consultarSaldo().multiply(percentual);
        this.depositar(rendimento);
    }
}
