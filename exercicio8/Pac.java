package exercicio8;

import exercicio6.Carrinho;
import java.math.BigDecimal;

public class Pac implements CalculadoraFrete {
    public BigDecimal calcular(Carrinho pedido) { return BigDecimal.valueOf(10); }
}
