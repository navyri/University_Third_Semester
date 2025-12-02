public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    public String correr(){
        System.out.println(this.nombre + " esta corriendo");
    }
}
