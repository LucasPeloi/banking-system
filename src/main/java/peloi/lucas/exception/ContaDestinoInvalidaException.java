package peloi.lucas.exception;

public class ContaDestinoInvalidaException extends RuntimeException {
    public ContaDestinoInvalidaException() {
        super("Conta de destino inválida.");
    }
}
