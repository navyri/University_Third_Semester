public class Factura {

    private double monto;
    private double impuesto;
    private int idFactura;

    // CONSTRUCTOR
    public Factura(double monto, double impuesto, int idFactura) {
        this.monto = monto;
        this.impuesto = impuesto;
        this.idFactura = idFactura;
    }

    // GETTERS & SETTERS
    public double getMonto() {
        return this.monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public double getImpuesto() {
        return this.impuesto;
    }

    public void setImpuesto(double impuesto) {
        this.impuesto = impuesto;
    }

    public int getIdFactura() {
        return this.idFactura;
    }

    public void setIdFactura(int idFactura) {
        this.idFactura = idFactura;
    }

    // FUNCION
    public double calcularTotal(){
        return monto + (monto * impuesto);
    }
}
