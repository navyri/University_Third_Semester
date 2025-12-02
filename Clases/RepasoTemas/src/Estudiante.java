public class Estudiante extends Persona{

    // ATRIBUTO
    // nivel de privacidad + tipo de dato + nombre atributo
    public String carrera;
    private String numeroIdentificacion; // para accederlo, debe ser por getters y setters

    // SETTERS
    // Cuando los argumentos se llaman diferente respecto al atributo no se debe de poner this.
    public void setNumeroIdentificacion(String ni) {
        this.numeroIdentificacion = ni;
    }
    // GETTERS
    // No recibe argumentos pero retorna
    public String getNumeroIdentificacion(){
        return this.getNumeroIdentificacion();
    }

    // CONSTRUCTOR
    // nivel de privacidad + mismo nombre de la clase

    // METODOS
 /*   public Estudiante(){
        super("Mariana", 20);
        this.carrera = carrera;
    } */

    // Argumentos, la sobrecarga debe de llevar diferentes tipos de valores
    public Estudiante(String nombre,String carrera) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.saludar();
    }

    public void saludar(){
        System.out.println("Hola soy " + this.nombre + " y mi identificacion es " + this.numeroIdentificacion);
    }


}
