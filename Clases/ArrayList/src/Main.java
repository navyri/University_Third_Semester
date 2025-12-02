import javax.swing.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        // ARRAT LIST
        // JOptionPane.showMessageDialog(null, "Software de Estudiantes");

        // List<TipoDeDato> nombreLista = new ArrayList<>();
        List<String> arregloEstudiantes = new ArrayList<>();

        /* int cantidadEstudiantes = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la cantidad de estudiantes a guardar"));

        for (int i = 0; i < cantidadEstudiantes; i++) {
            String nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre del estudiente #" + (i+1));
            arregloEstudiantes.add(nombre);
        }

        JOptionPane.showMessageDialog(null, arregloEstudiantes); */

        arregloEstudiantes.add("Navy");
        arregloEstudiantes.add("Juan Diego");
        arregloEstudiantes.add("Lily");
        arregloEstudiantes.add("Pili");
        arregloEstudiantes.add("Tinta");

        System.out.println(arregloEstudiantes);
        System.out.println("El estudiante en el indice 3 es: " + arregloEstudiantes.get(3));

        arregloEstudiantes.remove(3); // busca por posicion

        for (String nombre : arregloEstudiantes){ //
            System.out.println("Estudiante: " + nombre);
        }

        System.out.println(arregloEstudiantes.size());
        System.out.println(" ");



        // HASHSET
        Set<Integer> edades = new HashSet<>();
        edades.add(10);
        edades.add(20);
        edades.add(25);
        edades.add(19);
        edades.add(18);

        System.out.println(edades);

        System.out.println("Estudiante de 20 años?: " + edades.contains(20));

        edades.remove(25); // Busca por valor
        System.out.println(edades);
        System.out.println(" ");



        // HASHMAP
        Map<String, Integer> miMapitaDeEstudiantesDePooPreferidos = new HashMap<>();
        miMapitaDeEstudiantesDePooPreferidos.put("Mariana" , 20);
        miMapitaDeEstudiantesDePooPreferidos.put("Lily" , 31);
        miMapitaDeEstudiantesDePooPreferidos.put("Luis" , 20);

        System.out.println(miMapitaDeEstudiantesDePooPreferidos.get("Lily"));
        System.out.println(miMapitaDeEstudiantesDePooPreferidos);

        System.out.println("Existe Lily?: " + miMapitaDeEstudiantesDePooPreferidos.containsKey("Lily"));

        miMapitaDeEstudiantesDePooPreferidos.remove("Luis");

        // Recorrido por Key
        for (String nombre: miMapitaDeEstudiantesDePooPreferidos.keySet()){
            System.out.println(nombre);
        }

        // Recorrido por Valores
        for (Integer valor: miMapitaDeEstudiantesDePooPreferidos.values()){
            System.out.println(valor);
        }

        // Recorrido por ambas (Key y Valor)
        for (Map.Entry<String, Integer> entrada: miMapitaDeEstudiantesDePooPreferidos.entrySet()){
            System.out.println(entrada.getKey() + ": " + entrada.getValue());
        }
    }
}
