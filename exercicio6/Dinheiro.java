package exercicio6;

import java.math.BigDecimal;

public final class Dinheiro {
    private final BigDecimal valor;
    private final Moeda moeda;

    public Dinheiro(BigDecimal valor, Moeda moeda) {
        if (valor.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException();
        this.valor = valor;
        this.moeda = moeda;
    }

    public BigDecimal getValor() { return valor; }
    public Moeda getMoeda() { return moeda; }
}
