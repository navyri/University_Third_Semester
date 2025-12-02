public class Inversion {

    private String nombreAccion;
    private double montoInvertido;
    private double tasaRetornoAnual;
    private int cantidadAcciones;
    private String tipoActivo;
    private int valorAccion;

    // Constructor publico
    public Inversion (String nombre, double monto, double tasaRetorno, String tipo) {
        this.nombreAccion = nombre;
        this.montoInvertido = monto;
        this.tasaRetornoAnual = tasaRetorno;
        this.tipoActivo = tipo;
        valorAccion = 120;
        this.setCantidadAcciones();
    }

    // Getters
    public String getNombreAccion(){
        return this.nombreAccion;
    }

    public double getMontoInvertido(){
        return this.montoInvertido;
    }

    public double getTasaRetornoAnual(){
        return this.tasaRetornoAnual;
    }

    public String getTipoActivo(){
        return this.tipoActivo;
    }

    public double getCantidadAcciones(){
        return this.cantidadAcciones;
    }


    // Setters
    public void setNombreAccion(String nombre){
        this.nombreAccion = nombre;
    }

    public void setMontoInvertido(double monto){
        if (monto > 0 ) {
            this.montoInvertido = monto;
        } else {
            System.out.println("El monto debe ser positivo");
        }
    }

    public void setTasaRetornoAnual(double tasaRetorno){
        this.tasaRetornoAnual = tasaRetorno;
    }

    public void setTipoActivo(String tipo){
        if (tipo != null && !tipo.trim().isEmpty()) { //  tipo.length() > 0
            this.tipoActivo = tipo;
        } else {
            System.out.println("El tipo de activo es obligatorio");
        }
    }

    public double setCantidadAcciones() {
        return this.cantidadAcciones = (int) (this.montoInvertido / this.valorAccion);
    }


    // Logica de inversion

    public double calcularRetornoEstimadoAnual() {
        return this.montoInvertido * (this.tasaRetornoAnual / 100);
    }

    public void simularCrecimiento(int anos){
        if (anos > 0) {
            double valorActual = montoInvertido;
            for (int i = 0; i < anos; i++) {
                valorActual += valorActual*(this.tasaRetornoAnual);
            }
            System.out.println("El valor estimado despues de " + anos + " años es de: $" + valorActual + ", para la accion: " + nombreAccion);

        } else {
            System.out.println("Debe ingresar años positivos");
        }
    }



}
