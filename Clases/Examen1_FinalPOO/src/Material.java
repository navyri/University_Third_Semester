public abstract class Material {

    private String titulo;
    private int identificador;
    private  int anioPublicacion;

    public Material(String titulo, int identificador, int anioPublicacion) {
        this.titulo = titulo;
        this.identificador = identificador;
        this.anioPublicacion = anioPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getIdentificador() {
        return identificador;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    abstract void mostrarDetalles();

}
