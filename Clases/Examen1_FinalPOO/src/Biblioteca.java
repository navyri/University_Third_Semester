import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Material> materiales = new ArrayList<>();

    public void agregarMaterial(Material m) {
        materiales.add(m);
    }

    public void listarTodosLosMateriales(){
        for (Material m : materiales) {
            m.mostrarDetalles();
        }
    }

    public void prestarLibro(String titulo) {
        for (Material libro : materiales) {
            if (libro instanceof Libro && libro.getTitulo().equals(titulo)) {
                if (!((Libro) libro).estaPrestado()) {
                    ((Libro) libro).prestar();
                } else {
                    System.out.println("Este libro ya está prestado");
                }
                return;
            }
        }
        System.out.println("Libro no encontrado");
    }
}
