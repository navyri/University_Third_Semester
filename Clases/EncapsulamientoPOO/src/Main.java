public class Main {

    public static void main(String[] args) {


        /* Auto obj_auto = new Auto();
        obj_auto.marca = "BYD";
        obj_auto.modelo = 2025;
        obj_auto.color = "Negro";

        System.out.println("Datos del auto: " + obj_auto.marca);
        System.out.printf("Marca: %s \n Modelo: %s \n Color: %s", obj_auto.marca, obj_auto.modelo, obj_auto.color); */


        /* Persona obj_Persona = new Persona();

        obj_Persona.nombre = "Mariana";
        obj_Persona.setSueldo(-1000000);
        obj_Persona.saludar(); // Se accede por medio de un metodo dentro de la clase */

        // Constructor
        Inversion obj_inversion = new Inversion("Apple", 5000, 2.9, "Acciones");

        System.out.printf("Retorno anual estimado: $%s", obj_inversion.calcularRetornoEstimadoAnual());
        System.out.println();
        obj_inversion.simularCrecimiento(5);
        System.out.println("La cantidad de acciones que puedes comprar con el monto: " + obj_inversion.getMontoInvertido() + " es de " + obj_inversion.getCantidadAcciones());
    }
}
