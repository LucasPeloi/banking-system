package peloi.lucas.service;

import peloi.lucas.model.Conta;
import peloi.lucas.model.Movimentacao;
import peloi.lucas.model.TipoMovimentacao;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtratoService {
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public void imprimir(Conta conta) {
        imprimirCabecalho(conta);
        imprimirMovimentacoes(conta);
        imprimirRodape(conta);

    }

    private void imprimirCabecalho(Conta conta) {
        String dataAtual = LocalDateTime.now().format(DATE_FORMATTER);

        System.out.println("==============================");
        System.out.println("         Peloi Bank");
        System.out.println("Data: "+ dataAtual);
        System.out.println("==============================\n");
        System.out.println("Cliente:  " + conta.getCliente().getNome());
        System.out.println("Conta:  " + conta.getNumero() + "\n");
    }

    private void imprimirMovimentacoes(Conta conta) {

        if (conta.getHistorico().isEmpty()) {
            System.out.println("Nenhuma movimentação realizada.");
        } else {
            String formatoCabecalho = "%-18s %-15s %11s%n";
            String formatoLinha = "%-18s %-15s R$ %+8.2f%n";

            System.out.printf(formatoCabecalho, "DATA/HORA", "TIPO", "VALOR");
            System.out.println("-".repeat(46));

            for (Movimentacao movimentacao : conta.getHistorico()) {
                System.out.printf(
                        formatoLinha,
                        movimentacao.getData().format(DATE_FORMATTER),
                        movimentacao.getTipo(),
                        movimentacao.getValor()
                );

                if (movimentacao.getTipo() == TipoMovimentacao.TRANSFERENCIA
                        && movimentacao.getDestino() != null) {
                    System.out.printf("   -> Para %s - Conta: %d%n",
                            movimentacao.getDestino().getCliente().getNome(),
                            movimentacao.getDestino().getNumero());
                }
            }
        }

    }

    private void imprimirRodape(Conta conta) {
        System.out.println();

        System.out.println("-".repeat(46));
        System.out.printf("%-34s R$ %8.2f%n", "SALDO ATUAL", conta.getSaldo());
    }

}
