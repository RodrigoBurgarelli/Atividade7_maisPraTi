package exercicio7;

public class MainEx7 {
    public static void main(String[] args) {
        InMemoryRepository<Produto, Integer> repo = new InMemoryRepository<>();

        Produto p1 = new Produto(1, "Cadeira");
        Produto p2 = new Produto(2, "Mesa");

        repo.salvar(p1);
        repo.salvar(p2);

        System.out.println("Todos: " + repo.listarTodos());
        System.out.println("Buscar ID=1: " + repo.buscarPorId(1).orElse(null));

        repo.remover(1);
        System.out.println("Após remover: " + repo.listarTodos());

        try {
            repo.remover(99);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
