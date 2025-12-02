public class Main {
    public static void main(String[] args) {

        FacturaSinSolid objFacturaSinSolid = new FacturaSinSolid(4000, 0.19, 1);
        objFacturaSinSolid.imprimirFactura();
        objFacturaSinSolid.guardarFactura("FacturaN3");


        // LLAMADO CON PRACTICAS DE RESPONSABILIDAD UNICA
        Factura objFactura2 = new Factura(3000, 0.16, 324);
        ImprimirFactura impresora = new ImprimirFactura();
        impresora.imprimirFactura(objFactura2);
        DigitalizarFactura generador = new DigitalizarFactura();
        generador.guardarFactura(objFactura2, "OtraFactura.txt");
    }
}
