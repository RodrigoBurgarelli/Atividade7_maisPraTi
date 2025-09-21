package exercicio1;

public class MainEx1 {
    public static void main(String[] args) {
        Produto p1 = new Produto("Notebook", 3000.00, 10);
        System.out.println(p1);

        p1.setPreco(2800.00);
        p1.setQuantidadeEmEstoque(8);
        System.out.println(p1);

        try {
            p1.setPreco(-50); 
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            Produto p2 = new Produto("", 100, 5); 
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
