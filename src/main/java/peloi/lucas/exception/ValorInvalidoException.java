package peloi.lucas.exception;

public class ValorInvalidoException extends RuntimeException {
    public ValorInvalidoException() {
        super("O valor deve ser maior que zero.");
    }
}
