// COMPARABLE
public class Personas implements Comparable<Personas> {

    private String nombre;
    private double precio;
    // private double peso;

    public Personas (String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }


    // GETTERS
    public String getNombre() {
        return this.nombre;
    }

    public double getPrecio() {
        return this.precio;
    }

    // SETTERS

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString(){
        return "Producto {nombre = "+ this.nombre +", precio = "+ this.precio +"}";
    }

    @Override
    public int compareTo(Personas personita){
        // return personita.getNombre().compareTo(this.nombre);

        // retornar de forma ascendente
        // return this.nombre.compareTo(personita.getNombre());

        // retornar de forma descendente
        return  personita.getNombre().compareTo(this.nombre);
    }

}
