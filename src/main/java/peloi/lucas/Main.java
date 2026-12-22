package peloi.lucas;

import peloi.lucas.model.Cliente;
import peloi.lucas.model.Conta;
import peloi.lucas.model.ContaCorrente;
import peloi.lucas.model.ContaPoupanca;
import peloi.lucas.service.ContaService;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Cliente cliente1;
        Cliente cliente2;
        Conta conta1;
        Conta conta2;
        try {
            cliente1 = new Cliente(1,"Lucas Peloi", "11111111111", "44999999991");
            cliente2 = new Cliente(2,"Kamilly", "11111111112", "44999999992");


        conta1 = ContaService.criarContaCorrente(cliente1);
        conta2 = ContaService.criarContaPoupanca(cliente2);

        conta1.depositar(new BigDecimal("2000.00"));
        conta1.sacar(new BigDecimal("350.00"));
        conta1.transferir(conta2, new BigDecimal("500.00"));

        conta1.imprimirExtrato();
        conta2.imprimirExtrato();
        }catch(Exception e){
            System.out.printf("Erro ao executar sistema: %s%n", e.getMessage());
        }
    }
}
