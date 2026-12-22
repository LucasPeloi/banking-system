package peloi.lucas.service;

import peloi.lucas.model.Cliente;
import peloi.lucas.model.ContaCorrente;
import peloi.lucas.model.ContaPoupanca;

public class ContaService {
    public static ContaCorrente criarContaCorrente(Cliente cliente){
        return new ContaCorrente(cliente);
    }

    public static ContaPoupanca criarContaPoupanca(Cliente cliente){
        return new ContaPoupanca(cliente);
    }

}
