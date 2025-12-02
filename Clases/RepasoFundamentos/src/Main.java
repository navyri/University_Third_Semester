import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // DECLARACION DE VARIABLES
        int edad; // Declarada
        String nombre;
        double valorDescuento;

        // ASIGNACION = / ==
        boolean esVerdadero = true; // Inicializada
        valorDescuento = 47.6;

        // ENTRADA Y SALIDA DE DATOS
        Scanner teclado = new Scanner(System.in); // Entrada de datos
        System.out.print("Por favor ingrese su nombre: ");
        nombre = teclado.next(); // Capturar datos
        System.out.println(nombre); // Salida de datos

        System.out.println(" ");

        System.out.print("Hola " + nombre + " ahora ingrese su edad: ");
        edad = teclado.nextInt();
        System.out.println("Su edad es de " + edad);

        System.out.println(" ");

        System.out.print("Ingrese su temperatura para saber si tiene fiebre: ");
        double temperatura = teclado.nextDouble();
        System.out.println("Su temperatura es de " + temperatura);

        // CONDICIONALES
        // Condicional Si
        if (temperatura > 38) {
            System.out.println("Estas que ardes");
            if (edad < 2) {
                System.out.println("Se le va a morir la cria brosito");
            }
        } else if (temperatura == 38) {
            System.out.println("Estas entre la espada y la pared, ojito");
        } else {
            System.out.println("Estas bien, dramatico qliao");
        }
        // Bloques separados, no excluyentes
        if (edad >= 18) {
            System.out.println("Eres legal, ahuevo");
        }
        if (edad == 18) {
            System.out.println("A ver, saca la cedula");
        }

        System.out.println(" ");

        // Condicion de casos
        int dia = 3;
        String nombreDia;
        switch (dia){
            case 1:
                nombreDia = "Lunes";
                break;
            case 2:
                nombreDia = "Martes";
                break;
            case 3:
                nombreDia = "Miercoles";
                break;
            case 4:
                nombreDia = "Jueves";
                break;
            case 5:
                nombreDia = "Viernes";
                break;
            case 6:
                nombreDia = "Sabado";
                break;
            case 7:
                nombreDia = "Domingo";
                break;
            default:
                nombreDia="Algun otro dia, no lo se";
                break;
        }
        System.out.println("El nombre del dia es: " + nombreDia);
        System.out.println(" ");

        // CICLOS
        // Ciclo for
        for (int i = 0; i < 5; i++){
            System.out.println("Iteracion #" + i);
            System.out.println("EIA");
            if (i == 3) {
                i = 6; // Forzar cierre, romper ciclo for
            }
        }

        // Ciclo do while
        String decision = "Si";
        do {
            System.out.println("Seguro que desea continuar?");
            decision = teclado.next();
        } while (decision.equals("Si"));
        System.out.println("Se ha salido del sistema");
    }
}
