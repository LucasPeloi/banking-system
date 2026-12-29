package peloi.lucas.exception;

public class ContaEncerramentoComSaldoException extends RuntimeException {
    public ContaEncerramentoComSaldoException() {
        super("Erro ao encerrar conta. Saldo diferente de 0.");
    }
}
