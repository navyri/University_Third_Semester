import java.util.Comparator;

public class CompararPorPrecio implements Comparator<Personas> {

    @Override
    public int compare(Personas personaUno, Personas personaDos) {
        return Double.compare(personaUno.getPrecio(), personaDos.getPrecio());
    }


}
