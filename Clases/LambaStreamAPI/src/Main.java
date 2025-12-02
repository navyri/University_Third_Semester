import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<String> nombres = Arrays.asList("Carlos", "Mariana", "Samuel", "Lily");
        System.out.println(nombres);
        Collections.sort(nombres,(s1,s2) -> s1.compareTo(s2)); // (a,b) -> a+b | funcion lambda
        System.out.println(nombres);
        System.out.println(" ");

        String operacion = "restar";
        int primerNumero = 5, segundoNumero = 3;

        /* switch (operacion) {
            case "sumar":
                resultado = primerNumero + segundoNumero;
                break;
            default:
                resultado = 0;
        } */

        int resultado = switch (operacion) {
            case "restar" -> primerNumero - segundoNumero;
            case "sumar" -> primerNumero + segundoNumero;
            case "dividir" ->  segundoNumero != 0 ? primerNumero / segundoNumero : 0;
            default -> 0;
        };

        System.out.println("RESULTADO: " + resultado);
        System.out.println(" ");



        List<Estudiantes> estudiantes = new ArrayList<>();
        estudiantes.add(new Estudiantes("Mariana", 4, 20));
        estudiantes.add(new Estudiantes("Carlos", 4.1, 19));
        estudiantes.add(new Estudiantes("Pablo", 2, 20));
        estudiantes.add(new Estudiantes("Isabela", 1, 18));

        Collections.sort(estudiantes, (e1, e2) -> Double.compare(e1.getNota(), e2.getNota()));
        System.out.println(estudiantes);

        List<String> lenguajesFavoritos = Arrays.asList("Java", "Python", "JavaScript", "C++", "Go", "Ruby", "C#");
        List<String> lenguajeConJ = lenguajesFavoritos.stream()
                .filter(l -> l.startsWith("J"))
                .collect(Collectors.toList());
        System.out.println("LENGUAJES CON J: " + lenguajeConJ);
        System.out.println(" ");


        List<String> losMaquetos = estudiantes.stream()
                .filter(e -> e.getNota() < 3) // Filtrar por condicion
                .map(e -> e.getNombre())// Transformar objeto
                .sorted()
                .collect(Collectors.toList()); // Recolectar dato especifico
        System.out.println("LOS ESTUDIANTES MAQUETOS SON: " + losMaquetos);

        long cantidadMaquetos = estudiantes.stream()
                .filter(e -> e.getNota() < 3)
                .count();
        System.out.println("LA CANTIDAD DE LOS QUE PERDIO ES: " + cantidadMaquetos);
    }



}
