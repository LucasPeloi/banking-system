package peloi.lucas;

import peloi.lucas.model.Cliente;
import peloi.lucas.model.Conta;
import peloi.lucas.model.ContaCorrente;
import peloi.lucas.model.ContaPoupanca;

import java.math.BigDecimal;

public class Main {
    static void main() {
        Cliente cliente1 = null;
        Cliente cliente2 = null;
        Conta conta1 = null;
        Conta conta2 = null;
        try {
            cliente1 = new Cliente(1,"Lucas Peloi", "11111111111", "44999999991");
            cliente2 = new Cliente(2,"Kamilly", "11111111112", "44999999992");
        }catch(Exception e){
            System.out.printf("Erro ao criar cliente: %s\n",e.getMessage());
        }

        conta1 = new ContaCorrente(cliente1);
        conta2 = new ContaPoupanca(cliente2);

        conta1.depositar(BigDecimal.valueOf(2000.00));
        conta1.sacar(BigDecimal.valueOf(350.00));
        conta1.transferir(conta2, BigDecimal.valueOf(500.00));

        conta1.imprimirExtrato();
        conta2.imprimirExtrato();
    }
}
