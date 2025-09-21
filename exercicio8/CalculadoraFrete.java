package exercicio8;

import exercicio6.Carrinho;
import java.math.BigDecimal;

public interface CalculadoraFrete {
    BigDecimal calcular(Carrinho pedido);
}
