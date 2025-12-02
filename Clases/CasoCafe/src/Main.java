import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("CaffeUltra2000Machine");
        // Llamada a metodo
        Menu();
        int opcion = scanner.nextInt();
        if (opcion == 1){
            Cafetera objCafetera = new Cafetera();
            objCafetera.hacerCafe();
            System.out.println(objCafetera.estadoCafetera);
        } else if (opcion == 2){
            System.out.print("Ingrese la cantidad de grmos de cafe que desea: ");
            double grCafe = scanner.nextDouble();
            Cafetera objCafetera = new Cafetera(200);
            // objCafetera.setGrCafe(grCafe);
            System.out.println(objCafetera.estadoCafetera);
            objCafetera.hacerCafe(grCafe);
        } else if (opcion == 3) {
            System.out.print("Ingrese el tipo de preparacion\n(Americano, Coldbrew, Expresso\nDijite su eleccion:");
            String tipoVaso = scanner.next();
            Cafetera objCafetera = new Cafetera(200);
            objCafetera.hacerCafe();
        }
    }

    public static void Menu(){
        System.out.print("Las opcioners son:\n1. Cafe Estandar\n2. Escoger intensidad\n3.Escojer tipo vaso\nIngrese su opcion: ");
    }
}
