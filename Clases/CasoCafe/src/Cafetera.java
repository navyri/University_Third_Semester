public class Cafetera {

    private double mlAgua;
    private double grCafe;
    public String estadoCafetera;

    // Getters
    public double getMlAgua() {
        return mlAgua;
    }

    public double getGrCafe() {
        return grCafe;
    }

    // Setters
    public void setMlAgua(double mlAgua) {
        this.mlAgua = mlAgua;
    }

    public void setGrCafe(double grCafe) {
        this.grCafe = grCafe;
    }

    // Constructores
    public Cafetera(){
        this.mlAgua = 100;

    }

    public Cafetera(double mlAgua) {
        this.estadoCafetera = "Encendida";
        this.mlAgua = mlAgua;
    }

    public void hacerCafe(){
        // para cafe estandar
        this.grCafe = 18;
        double precio = this.calcularPrecioCafe();
        System.out.println("Por tu cafe estandar debes pagar $" + this.calcularPrecioCafe());
    }

    public void hacerCafe(double grCafe) {
        this.grCafe = grCafe;
        double precio = this.calcularPrecioCafe();
        System.out.println("Por un cafe " + this.grCafe + " debe pagar " + this.calcularPrecioCafe());
    }

    public void hacerCafe(String tipoVaso) {
        if (tipoVaso.equals("Americano")){
            this.grCafe = 18;
        } else if (tipoVaso.equals("Coldbrew")){
            this.grCafe = 25;
        } else if (tipoVaso.equals("Expresso")){
            this.grCafe = 30;
        } else {
            System.out.println("Usted es tonoto");
        }

    }

    // Metodos
    private double calcularPrecioCafe(){
        double precioCafe = this.grCafe * 400;
        return precioCafe;
    }
}
