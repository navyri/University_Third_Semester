public class ImprimirFactura {

    public void imprimirFactura(Factura objFactura){
        System.out.println("FACTURA DE VETERINARIA");
        System.out.println("- ID Factura: " + objFactura.getIdFactura());
        System.out.println("- Total pagar: " + objFactura.calcularTotal());
    }

}
