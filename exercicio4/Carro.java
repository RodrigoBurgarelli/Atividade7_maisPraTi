package exercicio4;

public class Carro implements IMeioTransporte {
    private int velocidade = 0;
    private final int max = 180;

    public void acelerar() { velocidade = Math.min(velocidade + 10, max); }
    public void frear() { velocidade = Math.max(velocidade - 10, 0); }
    public int getVelocidadeAtual() { return velocidade; }
    public String toString() { return "Carro v=" + velocidade; }
}
