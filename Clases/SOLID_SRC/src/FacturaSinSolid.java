import java.io.FileWriter;
import java.io.IOException;

public class FacturaSinSolid {

    private double monto;
    private double impuesto;
    private int idFactura;

    // CONSTRUCTOR
    public FacturaSinSolid(double monto, double impuesto, int idFactura) {
        this.monto = monto;
        this.impuesto = impuesto;
        this.idFactura = idFactura;
    }

     // FUNCION
    public double calcularTotal(){
        return monto + (monto * impuesto);
    }

    public void imprimirFactura(){
        System.out.println("FACTURA DE VETERINARIA");
        System.out.println("- ID Factura: " + idFactura);
        System.out.println("- Total pagar: " + calcularTotal());
    }

    public void guardarFactura(String nombreArchivo){
        String separador = System.getProperty("file.separator");
        String rutaBase = System.getProperty("user.home");
        String nombreCarpeta = "Downloads";

        String directorio = rutaBase + separador + nombreCarpeta;
        String rutaCompleta = directorio + separador + nombreArchivo;

        try (FileWriter writer = new FileWriter(rutaCompleta)) {
            String contenido = "- FacturaID: " + this.idFactura + "\n- Total: " + this.calcularTotal();
            writer.write(contenido);
            System.out.println("Factura generada");
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

    }

}
