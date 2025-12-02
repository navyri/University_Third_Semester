public class Revista extends Material {

    private int numeroEdicion;

    public Revista(int numeroEdicion, String titulo, int identificador, int anioPublicacion) {
        super(titulo, identificador, anioPublicacion);
        this.numeroEdicion = numeroEdicion;
    }


    @Override
    public void mostrarDetalles() {
        System.out.println("- Titulo: " + getTitulo() + "\n- Identificador: " + getIdentificador() + "- Año Publicacion: " + getAnioPublicacion());
        System.out.println("- Numero Edicion: " + numeroEdicion);
    }
}
