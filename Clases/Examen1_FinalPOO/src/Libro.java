public class Libro extends Material implements Prestable {
    private String autor;
    private boolean prestado;

    public Libro(String autor, boolean prestado, String titulo, int identificador, int anioPublicacion) {
        super(titulo, identificador, anioPublicacion);
        this.autor = autor;
        this.prestado = prestado;
    }

    @Override
    void mostrarDetalles() {
        System.out.println("- Titulo: " + getTitulo());
        System.out.println("- Autor: " + autor);
        System.out.println("- Estado: " + (prestado ? "Prestado" : "Disponible"));
    }

    @Override
    public void prestar() {
        if (!prestado) {
            prestado = true;
            System.out.println("Libro prestado correctamente");
        } else {
            System.out.println("El libro ya está prestado");
        }
    }

    @Override
    public void devolver() {
        if (prestado) {
            prestado = false;
            System.out.println("Libro devuelto correctamente");
        } else {
            System.out.println("El libro no estaba prestado");
        }
    }

    @Override
    public boolean estaPrestado() {
        return prestado;
    }
}
