package exercicio4;

public class Bicicleta implements IMeioTransporte {
    private int velocidade = 0;
    public void acelerar() { velocidade = Math.min(velocidade + 5, 40); }
    public void frear() { velocidade = Math.max(velocidade - 5, 0); }
    public int getVelocidadeAtual() { return velocidade; }
    public String toString() { return "Bicicleta v=" + velocidade; }
}
