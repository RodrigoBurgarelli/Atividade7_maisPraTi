package exercicio7;

import java.util.*;

public interface IRepository<T extends Identificavel<ID>, ID> {
    T salvar(T entidade);
    java.util.Optional<T> buscarPorId(ID id);
    java.util.List<T> listarTodos();
    void remover(ID id) throws EntidadeNaoEncontradaException;
}
