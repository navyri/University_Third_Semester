import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DigitalizarFactura {

    public void guardarFactura(Factura objFactura, String nombreArchivo){

        String rutaBase = System.getProperty("user.home");
        Path rutaCompleta = Paths.get(rutaBase, "Downloads", nombreArchivo);
        String rutaFinal = rutaCompleta.toString();

        try (FileWriter writer = new FileWriter(rutaFinal)) {

            String contenido = String.format("Factura ID: %d | Monto Base: %.2f | Impuesto: %.2f | Total: %.2f",
            objFactura.getIdFactura(), objFactura.getMonto(), objFactura.getImpuesto(), objFactura.calcularTotal());

            writer.write(contenido);
            System.out.println("Factura generada");

        } catch (IOException e) {

            System.err.println(e.getMessage());

        }

    }

}
