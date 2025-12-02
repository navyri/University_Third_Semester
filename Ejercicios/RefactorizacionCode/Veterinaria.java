import java.util.Scanner;

public class GestionCitasVeterinarias {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Datos del dueño, la mascota y de la cita
        String nombreDueño = "Carlos Gómez";
        String telefonoDueño = "3001234567";
        String nombreMascota = "Max";
        String especieMascota = "Perro";
        String nombreVeterinario = "Dra. Ana Torres";
        String fechaCita = "15/11/2024";
        String horaCita = "10:30 AM";
        String motivoCita = "Vacunación anual";
        double costoBaseCita = 35000.0;
        
        System.out.println("--- Información agendamiento ---");
        // mostramos los datos de la cita o agendamiento con su precio base
        System.out.println("\nDetalles de la Cita:");
        System.out.println("Fecha: " + fechaCita);
        System.out.println("Hora: " + horaCita);
        System.out.println("Motivo: " + motivoCita);
        System.out.println("Costo base: $" + costoBaseCita);
        
        // Calculamos la cotización de la factura
        double totalFactura = costoBaseCita;
        // Primero preguntamos por los medicamentos
        System.out.print("\n¿Se usaron medicamentos en la cita? (s/n): ");
        String respuestaMed = scanner.nextLine();
        
        if (respuestaMed.equalsIgnoreCase("s")) {
            System.out.print("¿Cuántos tipos de medicamentos se usaron?: ");
            int numMedicamentos = scanner.nextInt();
            // pedimos los datos de los medicamentos
            
            for (int i = 0; i < numMedicamentos; i++) {
                System.out.print("Ingrese el nombre del medicamento #" + (i + 1) + ": ");
                String nombreMed = scanner.nextLine();
                System.out.print("Ingrese el precio unitario de " + nombreMed + ": ");
                double precioMed = scanner.nextDouble();
                System.out.print("Ingrese la cantidad de " + nombreMed + ": ");
                int cantidadMed = scanner.nextInt();
                scanner.nextLine(); 
                // calculamos el sbutotal por cada medicamento
                // y acumulamos en una variable totalFactura
                double subtotalMed = precioMed * cantidadMed;
                totalFactura += subtotalMed;
                System.out.println("Subtotal por " + nombreMed + ": $" + subtotalMed);
            }
        }

        System.out.print("\n¿Se usaron otros servicios (exámenes, procedimientos, etc.)? (s/n): ");
        String respuestaServ = scanner.nextLine();
        // preguntamos si hubo otros servicios
        // adicionales a los medicamentos
        if (respuestaServ.equalsIgnoreCase("s")) {
            System.out.print("¿Cuántos otros servicios se usaron?: ");
            int numServicios = scanner.nextInt();
            scanner.nextLine(); 
            
            for (int i = 0; i < numServicios; i++) {
                // Solicitamos el nombre del servicio y su costo
                // ejemplo puede ser un examen o tomar una radiografía
                System.out.print("Ingrese el nombre del servicio #" + (i + 1) + ": ");
                String nombreServ = scanner.nextLine();
                System.out.print("Ingrese el costo del servicio: ");
                double costoServ = scanner.nextDouble();
                scanner.nextLine(); 
                // acumulamos el costo del servicio en la factura
                totalFactura += costoServ;
                System.out.println("Costo de " + nombreServ + " agregado: $" + costoServ);
            }
        }
        // mostramos el costo final de la factura
        System.out.println("\n--- Resumen de la Factura ---");
        System.out.println("Costo base de la cita: $" + costoBaseCita);
        System.out.println("------------------------------------");
        System.out.println("TOTAL A PAGAR: $" + totalFactura);

        scanner.close();
    }
}