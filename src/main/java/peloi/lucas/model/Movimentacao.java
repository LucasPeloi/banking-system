package peloi.lucas.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Movimentacao {
    private TipoMovimentacao tipo;
    private BigDecimal valor;
    private LocalDateTime data;
    private Conta destino;
    private Conta origem;

    public Movimentacao(TipoMovimentacao tipo, BigDecimal valor, LocalDateTime data) {
        this.tipo = tipo;
        this.valor = valor;
        this.data = data;
    }

    public Movimentacao(TipoMovimentacao tipo, BigDecimal valor, LocalDateTime data , Conta origem, Conta destino) {
        this.tipo = tipo;
        this.valor = valor;
        this.data = data;
        this.origem = origem;
        this.destino = destino;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDateTime getData() {
        return data;
    }

    public Conta getDestino() {
        return destino;
    }

    public Conta getOrigem() {
        return origem;
    }

}
