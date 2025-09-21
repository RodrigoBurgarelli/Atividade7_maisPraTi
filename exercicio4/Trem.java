package exercicio4;

public class Trem implements IMeioTransporte {
    private int velocidade = 0;
    private final int max = 120;
    public void acelerar() { velocidade = Math.min(velocidade + 8, max); }
    public void frear() { velocidade = Math.max(velocidade - 20, 0); }
    public int getVelocidadeAtual() { return velocidade; }
    public String toString() { return "Trem v=" + velocidade; }
}
