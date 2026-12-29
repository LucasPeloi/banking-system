package peloi.lucas.exception;

import peloi.lucas.model.TipoMovimentacao;

public class ContaEncerradaOperacaoIndisponivelException extends RuntimeException {
    public ContaEncerradaOperacaoIndisponivelException(TipoMovimentacao tipoMovimentacao) {
        super("Erro ao realizar "+ tipoMovimentacao.toString() +", conta com conta encerrada");
    }
}
