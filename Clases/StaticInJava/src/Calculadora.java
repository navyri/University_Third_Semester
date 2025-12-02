// Clase Calculadora
public class Calculadora {

    public static double numeroUno = 10;
    public static double numeroDos = 0;
    public static int contador = 0;

    // Creacion de metodos
    public static double sumar(){
        return numeroUno + numeroDos;
    }

    public static double restar( int n1, int n2){
        return n1 - n2;
    }

    public static void multiplicar(){ // void, funciones vacia, no retorna algo en espaficico
        System.out.println(numeroUno * numeroDos);
    }

    public static double dividir() {
        if (numeroDos==0) {
            System.out.println("No es posible dividir por cero");
            return 0;
        }
            return numeroUno / numeroDos;
    }

    public static int contar() {
        contador++;
        return contador;
    }

}
