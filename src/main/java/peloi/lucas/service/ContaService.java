package peloi.lucas.service;

import peloi.lucas.exception.ContaEncerramentoComSaldoException;
import peloi.lucas.model.Cliente;
import peloi.lucas.model.Conta;
import peloi.lucas.model.ContaCorrente;
import peloi.lucas.model.ContaPoupanca;
import peloi.lucas.repository.ContaRepository;

import java.math.BigDecimal;

public class ContaService {
    private static int ultimoNumero = 1; // Primeira conta iniciada em "1"


    public static ContaCorrente criarContaCorrente(Cliente cliente){
        ContaCorrente contaCorrente =  new ContaCorrente(gerarProximoNumero(),cliente);
        ContaRepository.save(contaCorrente);
        return contaCorrente;
    }

    public static ContaPoupanca criarContaPoupanca(Cliente cliente){
        ContaPoupanca contaPoupanca =  new ContaPoupanca(gerarProximoNumero(), cliente);
        ContaRepository.save(contaPoupanca);
        return contaPoupanca;
    }

    private static int gerarProximoNumero(){
        return ultimoNumero++;
    }

}
