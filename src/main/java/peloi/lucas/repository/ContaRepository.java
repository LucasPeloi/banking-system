package peloi.lucas.repository;

import peloi.lucas.exception.ContaNaoEncontradaException;
import peloi.lucas.model.Conta;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ContaRepository {
    private static final Map<Integer, Conta> contas = new LinkedHashMap<>();

     public static void save(Conta conta){
        contas.put(conta.getNumero(), conta);
     }

    public  static Conta findContaByNumero(int numeroConta){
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
