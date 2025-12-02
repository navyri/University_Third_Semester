public class Persona {

    public String nombre;
    private int sueldo;
    private int edad;
    private String direccion;

    public Persona(){
        this.edad = 20;
    }

    // Metodo dentro de la clase
    public void saludar(){
        System.out.println("Hola soy " + this.nombre + " y tengo " + this.edad + " años y tengo un salario de: " + this.sueldo);
    }

    // ENCAPSULAMIENTO
    // Getters (NO recibe argumentos, solo retornan)
    public int getSueldo(){
        return sueldo;
    }


    // Setters (reciben argumento. asignan valores, se pueden poner validaciones)
    public void setDireccion(String direccion){
        // Expresiones regulares en java
        if (direccion != null || direccion.trim().isEmpty()) {

        }
    }

    public void setSueldo(int sueldo) {
        if (sueldo < 0) {
            System.out.println("Solo se puede asignar numeros positivos");
        } else {
            this.sueldo = sueldo;
        }
    }

}
