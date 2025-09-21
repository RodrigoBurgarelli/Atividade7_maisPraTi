package exercicio7;

import java.util.*;

public class InMemoryRepository<T extends Identificavel<ID>, ID> implements IRepository<T, ID> {
    private final Map<ID, T> storage = new HashMap<>();

    public T salvar(T entidade) { storage.put(entidade.getId(), entidade); return entidade; }
    public java.util.Optional<T> buscarPorId(ID id) { return java.util.Optional.ofNullable(storage.get(id)); }
    public java.util.List<T> listarTodos() { return java.util.List.copyOf(storage.values()); }
    public void remover(ID id) {
        if (!storage.containsKey(id)) throw new EntidadeNaoEncontradaException("ID não encontrado.");
        storage.remove(id);
    }
}
