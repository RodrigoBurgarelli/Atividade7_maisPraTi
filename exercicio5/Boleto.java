package exercicio5;

import java.math.BigDecimal;

public class Boleto extends FormaPagamento {
    private String codigo;
    public Boleto(String codigo) { this.codigo = codigo; }

    public void validarPagamento() throws PagamentoInvalidoException {
        if (!codigo.matches("\\d{47}"))
            throw new PagamentoInvalidoException("Boleto inválido.");
    }

    public boolean processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        validarPagamento();
        return true;
    }
}
