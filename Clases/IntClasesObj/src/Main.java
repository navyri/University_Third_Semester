// importacion de scanner para ingresar datos por teclado
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Especificar tipo de dato (viene de una clase) + nombre del scanner + new Scanner(System.in);
        Scanner obj_scanner = new Scanner(System.in);

        System.out.print("Ingrese el primer numero: ");
        int n1 = obj_scanner.nextInt();
        obj_scanner.nextLine(); // Consumir el salto de línea pendiente
        System.out.print("Ingrese el segundo numero: ");
        int n2 = Integer.parseInt(obj_scanner.nextLine()); // Parseo


        // Creacion de instancia de un objeto (se pueden crear varios objetos)
        // Nombre del objeto por buena costumbre se usa el mismo nombre de la clase
        Calculadora calculadora = new Calculadora(n1, n2);

        System.out.println("Bienvenid@ " + calculadora.quienUsaCalculadora.nombre);

        System.out.println("El resultado de la resta es: " + calculadora.restar());
        System.out.println("El resultado de la suma es: " + calculadora.sumar());
        System.out.println("El resultado de la division es: " + calculadora.dividir());
        calculadora.multiplicar();
        System.out.println("El resultado de la potencia es: " + calculadora.elevar());
        calculadora.exponenciacion();

        System.out.println("Conteo: " + (calculadora.contar() + calculadora.contar()));

        // Limpiar memoria, no es obligatorio
        obj_scanner.close();
    }
}
