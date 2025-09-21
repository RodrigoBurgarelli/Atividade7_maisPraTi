package exercicio8;

import exercicio6.Carrinho;
import java.math.BigDecimal;

public class Sedex implements CalculadoraFrete {
    public BigDecimal calcular(Carrinho pedido) { return BigDecimal.valueOf(20); }
}
