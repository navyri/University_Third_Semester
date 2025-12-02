import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Caja<String> prendaDeRopa = new Caja<>("Camisas");
        System.out.println(prendaDeRopa.getContenido());

        Caja<Integer> numerosPlaca = new Caja<>(305);
        System.out.println(numerosPlaca.getContenido());

        String[] nombres = {"Luis", "Lily", "Mary"};

    }
}
