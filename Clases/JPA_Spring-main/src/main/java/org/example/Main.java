package org.example;
import org.example.Model.Juegos;
import org.example.Services.JuegoServices;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class Main {
    public static void main(String [] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    public CommandLineRunner run(JuegoServices juegoServices) {
        return args -> {
            System.out.println("--- BIENVENIDO AL SISTEMA ---");

            System.out.println("LISTADO DE JUEGOS");
            List<Juegos> juegos = juegoServices.getAllJuegos(); // Ejecutar medito y guardarlo en la lista

            juegos.forEach(System.out::println);


            // AGREGAR JUEGO
            System.out.println("INGRESE LOS DATOS DE UN JUEGO");
            Juegos objJuego = new Juegos(null, "Fatal Frame", "Terror", "Multiplataforma");

            Juegos juegoRegistrado = juegoServices.saveJuego(objJuego);

            System.out.println("LISTADO DE JUEGOS");
            juegos = juegoServices.getAllJuegos();


            // TRAER JUEGO POR MEDIO DEL ID
            System.out.println("TRAER ESTUDIANTE POR ID: ");
            Long idConsultar = 4L;

            juegoServices.getJuegoById(idConsultar).ifPresentOrElse(
                    System.out::println,
                    () -> System.out.println("No se encontro usuario")
            );

            Juegos informacionParaActualizar = new Juegos(null, "God of War", "Accion", "Multiplataforma");
            Juegos informacionActualizada = juegoServices.updateJuegoInfo(idConsultar, informacionParaActualizar);
            System.out.println("Juego actualizado: " + informacionActualizada);


            // ELIMINAR JUEGO POR MEDIO DE SU ID
            System.out.println("Eliminar estudiante con id 4");
            boolean resultado;
            resultado = juegoServices.deleteJuegoInfo(4L);

            if (resultado) {
                System.out.println("Se ha eliminado el juego exitosamente");
            } else {
                System.out.println("No se pudo eliminar el juego");
            }

        };
    }

}
