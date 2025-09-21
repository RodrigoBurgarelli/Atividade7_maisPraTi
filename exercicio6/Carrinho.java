package exercicio6;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class Carrinho {
    private final List<ItemCarrinho> itens;
    private final double cupom; // até 30%

    public Carrinho() { this.itens = List.of(); this.cupom = 0; }
    private Carrinho(List<ItemCarrinho> itens, double cupom) {
        this.itens = List.copyOf(itens); this.cupom = cupom;
    }

    public Carrinho adicionar(ItemCarrinho item) {
        List<ItemCarrinho> nova = new ArrayList<>(itens);
        nova.add(item);
        return new Carrinho(nova, cupom);
    }

    public Carrinho aplicarCupom(double porcentagem) {
        if (porcentagem < 0 || porcentagem > 30) throw new IllegalArgumentException();
        return new Carrinho(itens, porcentagem);
    }

    public BigDecimal total() {
        BigDecimal soma = BigDecimal.ZERO;
        for (ItemCarrinho i : itens) {
            soma = soma.add(i.getProduto().getPreco().getValor()
                    .multiply(BigDecimal.valueOf(i.getQuantidade())));
        }
        if (cupom > 0) {
            soma = soma.subtract(soma.multiply(BigDecimal.valueOf(cupom/100)))
                    .setScale(2, RoundingMode.HALF_EVEN);
        }
        return soma;
    }
}
