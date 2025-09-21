package exercicio5;

import java.math.BigDecimal;

public class MainEx5 {
    public static void main(String[] args) {
        FormaPagamento cartao = new CartaoCredito("1234567812345678");
        FormaPagamento boleto = new Boleto("12345678901234567890123456789012345678901234567");
        FormaPagamento pix = new Pix("chavepix@teste.com");

        try {
            System.out.println("Cartão: " + cartao.processarPagamento(new BigDecimal("100")));
            System.out.println("Boleto: " + boleto.processarPagamento(new BigDecimal("200")));
            System.out.println("Pix: " + pix.processarPagamento(new BigDecimal("300")));
        } catch (PagamentoInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            FormaPagamento cartaoInvalido = new CartaoCredito("111");
            cartaoInvalido.processarPagamento(new BigDecimal("50"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
