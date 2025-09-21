package exercicio8;

import exercicio6.Carrinho;
import java.math.BigDecimal;

public class Pedido {
    private Carrinho carrinho;
    private CalculadoraFrete estrategia;

    public Pedido(Carrinho carrinho, CalculadoraFrete estrategia) {
        this.carrinho = carrinho; this.estrategia = estrategia;
    }

    public void setEstrategia(CalculadoraFrete nova) { this.estrategia = nova; }

    public BigDecimal calcularFrete() { return estrategia.calcular(carrinho); }
}
