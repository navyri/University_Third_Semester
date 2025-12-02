import javax.xml.transform.Source;
import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {
        System.out.println(Calculadora.numeroUno); // Acceder a atributo de una clase

        System.out.println("Suma: " + Calculadora.sumar()); // Llamado a metodo

        double resultadoResta = Calculadora.restar(6, 3);
        System.out.println("Resta: " + resultadoResta);

        System.out.print("Multiplicacion: ");
        Calculadora.multiplicar();

        System.out.println("Division: " + Calculadora.dividir());

        System.out.println("Contador: " + Calculadora.contar());
    }
}
