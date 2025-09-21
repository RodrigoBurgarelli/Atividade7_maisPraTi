package exercicio4;

import java.util.List;

public class MainEx4 {
    public static void main(String[] args) {
        List<IMeioTransporte> meios = List.of(new Carro(), new Bicicleta(), new Trem());

        for (IMeioTransporte m : meios) {
            m.acelerar();
            m.acelerar();
            m.frear();
            System.out.println(m);
        }
    }
}
