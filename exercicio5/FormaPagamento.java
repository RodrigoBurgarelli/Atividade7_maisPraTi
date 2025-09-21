package exercicio5;

import java.math.BigDecimal;

public abstract class FormaPagamento {
    public abstract void validarPagamento() throws PagamentoInvalidoException;
    public abstract boolean processarPagamento(BigDecimal valor) throws PagamentoInvalidoException;
}
