package exercicio8;

import exercicio6.*;
import java.math.BigDecimal;

public class MainEx8 {
    public static void main(String[] args) {
        Produto p = new Produto("Monitor", new Dinheiro(new BigDecimal("800"), Moeda.BRL));
        Carrinho c = new Carrinho().adicionar(new ItemCarrinho(p, 1));

        Pedido pedido = new Pedido(c, new Sedex());
        System.out.println("Frete Sedex: " + pedido.calcularFrete());

        pedido.setEstrategia(new Pac());
        System.out.println("Frete Pac: " + pedido.calcularFrete());

        pedido.setEstrategia(new RetiradaNaLoja());
        System.out.println("Frete Retirada: " + pedido.calcularFrete());

        // Estratégia via lambda - frete grátis acima de 500
        pedido.setEstrategia(ped -> ped.total().compareTo(new BigDecimal("500")) > 0
                ? BigDecimal.ZERO : BigDecimal.valueOf(15));
        System.out.println("Frete Promocional: " + pedido.calcularFrete());
    }
}
