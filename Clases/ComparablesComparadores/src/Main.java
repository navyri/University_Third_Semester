import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Main {

    public static void main(String[] args) {

        List<Personas> objPersona = new ArrayList<>();
        // Personas objPersona1 = new Personas("Awiwi", 500);
        // objPersona.add(objPersona1);
        objPersona.add(new Personas("Diego", 200));
        objPersona.add(new Personas("Kou", 500));
        objPersona.add(new Personas("Judi", 5));

        System.out.println("ANTES DE ORDENAR:\n" + objPersona);

        Collections.sort(objPersona);
        System.out.println("DESPUES DE ORDENAR:\n" +objPersona);


        Collections.sort(objPersona, new CompararPorPrecio());
        System.out.println("ORDENAMIENTO POR COMPARE\n" + objPersona);
    }

}
