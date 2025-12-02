import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String nombre = scanner.nextLine();
        System.out.println(nombre);

        // Los estaticos no ocupan ser instanciados (para atributos y metodos)
        // Clase.nombre
        // public static String carrera; (en la clase de Estudiante)
        // Estudiante.carrera = "Ing de Sistemas";

        // Se instancia (para llamarla y llenar datos)
        Estudiante obj_estudiante = new Estudiante("Pedro", "Arquitectura");

        // SETT numeroIdentificacion
        obj_estudiante.setNumeroIdentificacion("10203042250");

        String result = obj_estudiante.correr();
        System.out.println(result);

    }
}
