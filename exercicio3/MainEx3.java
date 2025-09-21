package exercicio3;

import java.math.BigDecimal;
import java.util.List;

public class MainEx3 {
    public static void main(String[] args) {
        Funcionario g = new Gerente("João", new BigDecimal("10000"));
        Funcionario d = new Desenvolvedor("Maria", new BigDecimal("8000"));

        List<Funcionario> funcionarios = List.of(g, d);

        for (Funcionario f : funcionarios) {
            System.out.printf("%s - Salário: %s - Bônus: %s%n",
                    f.getNome(), f.getSalario(), f.calcularBonus());
        }
    }
}
