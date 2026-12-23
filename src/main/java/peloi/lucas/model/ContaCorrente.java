package peloi.lucas.model;

import java.math.BigDecimal;

public class ContaCorrente extends Conta{

    private static final BigDecimal TARIFA = BigDecimal.valueOf(5.00);

    public ContaCorrente(int numero, Cliente cliente) {
        super(numero, cliente);
    }

    @Override
    public String getTipoConta() {
        return "Conta Corrente";
    }

    @Override
    public void sacar(BigDecimal valor) {
        super.sacar(valor.add(TARIFA));
    }

}
