package peloi.lucas.service;

import peloi.lucas.exception.ContaNaoEncontradaException;
import peloi.lucas.model.Cliente;
import peloi.lucas.model.Conta;
import peloi.lucas.model.ContaCorrente;
import peloi.lucas.model.ContaPoupanca;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ContaService {
    private static final Map<Integer, Conta> contas = new LinkedHashMap<>();

    public static ContaCorrente criarContaCorrente(Cliente cliente){
        ContaCorrente contaCorrente =  new ContaCorrente(cliente);
        save(contaCorrente);
        return contaCorrente;
    }

    public static ContaPoupanca criarContaPoupanca(Cliente cliente){
        ContaPoupanca contaPoupanca =  new ContaPoupanca(cliente);
        save(contaPoupanca);
        return contaPoupanca;
    }

    public static void save(Conta conta){
        contas.put(conta.getNumero(), conta);
    }

    public static Conta findContaByNumero(int numeroConta){
        Conta conta = contas.get(numeroConta);
        if (conta == null){
            throw new ContaNaoEncontradaException();
        }
        return conta;
    }

    public static List<Conta> findAllContas(){
        return List.copyOf(contas.values());
    }

}
