package peloi.lucas.service;

import peloi.lucas.exception.ContaNaoEncontradaException;
import peloi.lucas.model.Cliente;
import peloi.lucas.model.Conta;
import peloi.lucas.model.ContaCorrente;
import peloi.lucas.model.ContaPoupanca;
import peloi.lucas.repository.ContaRepository;

import java.util.List;

public class ContaService {

    public static ContaCorrente criarContaCorrente(Cliente cliente){
        ContaCorrente contaCorrente =  new ContaCorrente(cliente);
        ContaRepository.save(contaCorrente);
        return contaCorrente;
    }

    public static ContaPoupanca criarContaPoupanca(Cliente cliente){
        ContaPoupanca contaPoupanca =  new ContaPoupanca(cliente);
        ContaRepository.save(contaPoupanca);
        return contaPoupanca;
    }

}
