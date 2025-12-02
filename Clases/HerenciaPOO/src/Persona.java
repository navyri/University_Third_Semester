public class Persona {

    String nombre;
    String hobbie;

    public Persona (String nombre, String hobbie){
        this.nombre = nombre;
        this.hobbie = hobbie;
    }

    @Override
    public String toString(){
        return "Soy " + this.nombre + ", me gusta " + this.hobbie;
    }

}
