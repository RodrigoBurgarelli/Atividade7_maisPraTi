package exercicio5;

import java.math.BigDecimal;

public class CartaoCredito extends FormaPagamento {
    private String numero;
    public CartaoCredito(String numero) { this.numero = numero; }

    public void validarPagamento() throws PagamentoInvalidoException {
        if (!numero.matches("\\d{16}"))
            throw new PagamentoInvalidoException("Cartão inválido.");
    }

    public boolean processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        validarPagamento();
        return true;
    }
}
