public class Estudiantes {

    private String nombre;
    private double nota;
    private int edad;

    // CONSTRUCTOR
    public Estudiantes(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    public Estudiantes(String nombre, double nota, int edad) {
        this.nombre = nombre;
        this.nota = nota;
        this.edad = edad;
    }


    // GETTERS & SETTERS
    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota() {
        return this.nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }


    @Override
    public String toString() {
        return "Estudiantes{" +
                "nombre='" + nombre + '\'' +
                ", nota=" + nota +
                '}';
    }
}
