package exercicio5;

import java.math.BigDecimal;

public class Pix extends FormaPagamento {
    private String chave;
    public Pix(String chave) { this.chave = chave; }

    public void validarPagamento() throws PagamentoInvalidoException {
        if (chave == null || chave.isEmpty())
            throw new PagamentoInvalidoException("Pix inválido.");
    }

    public boolean processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        validarPagamento();
        return true;
    }
}
