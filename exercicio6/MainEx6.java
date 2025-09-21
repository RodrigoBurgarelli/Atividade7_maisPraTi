package exercicio6;

import java.math.BigDecimal;

public class MainEx6 {
    public static void main(String[] args) {
        Produto p1 = new Produto("Mouse", new Dinheiro(new BigDecimal("50"), Moeda.BRL));
        Produto p2 = new Produto("Teclado", new Dinheiro(new BigDecimal("150"), Moeda.BRL));

        Carrinho c = new Carrinho()
                .adicionar(new ItemCarrinho(p1, 2))
                .adicionar(new ItemCarrinho(p2, 1));

        System.out.println("Total sem cupom: " + c.total());

        Carrinho c2 = c.aplicarCupom(20);
        System.out.println("Total com 20% off: " + c2.total());

        try {
            c.aplicarCupom(50); // inválido
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
