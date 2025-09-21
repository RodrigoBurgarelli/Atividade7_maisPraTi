package exercicio2;

public class MainEx2 {
    public static void main(String[] args) {
        ProdutoComDesconto p = new ProdutoComDesconto("Celular", 2000.00, 5);
        System.out.println("Preço original: " + p.getPreco());

        p.aplicarDesconto(20);
        System.out.println("Preço com desconto: " + p.getPreco());

        try {
            p.aplicarDesconto(60); 
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
