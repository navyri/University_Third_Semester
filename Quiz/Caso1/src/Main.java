import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Cafetera cafe = new Cafetera();

        System.out.println("BIENVENIDO");
        System.out.println("Por favor elija la opcion que desee de nuestro menu");
        System.out.println("1. Cafe estandar\n" +
                "2. Cafe personalizado\n" +
                "3. Cafe por tipo de vaso");
        System.out.print("Digite un numero del 1 al 3: ");
        int num = teclado.nextInt();

        switch (num) {
            case 1:
                cafe.hacerCafe();
                System.out.println("El precio de su cafe es: $" + cafe.calcularPrecio(cafe.getGramosCafe()));
                break;
            case 2:
                cafe.hacerCafe();
                System.out.print("Por favor ingrese los gramos de cafe que desee: ");
                int gramosDeCafe = teclado.nextInt();
                cafe.setGramosCafe(gramosDeCafe);
                cafe.hacerCafe(gramosDeCafe);
                System.out.println("El precio de su cafe es: $" + cafe.calcularPrecio(cafe.getGramosCafe()));
                break;
            case 3:
                teclado.nextLine();
                System.out.println("Elija la clase de vaso que desea");
                System.out.println("- Americano\n- ColdBrew\n- Expresso");
                System.out.print("Ingrese su eleccion: ");
                String tipoVaso = teclado.next();
                cafe.hacerCafe(tipoVaso.toLowerCase());
                System.out.println("El precio de su cafe es: $" + cafe.calcularPrecio(cafe.getGramosCafe()));
                break;
            default:
                System.out.println("Por favor ingrese un valor valido");
        }
    }
}
