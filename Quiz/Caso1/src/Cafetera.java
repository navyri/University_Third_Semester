public class Cafetera {

    // ATRIBUTOS
    private int nivelAgua;
    private int gramosCafe;
    private String estadoCafetera;
    private String tipoVaso;

    // CONSTRUCTOR
    public Cafetera (){
    }


    // METODOS
    public int hacerCafe(){
        return this.gramosCafe = 18;
    }

    public int hacerCafe(int gramosCafe){
        return this.gramosCafe = gramosCafe;
    }

    public String hacerCafe (String tipoVaso){
        switch (tipoVaso) {
            case "americano":
                this.gramosCafe = 18;
                System.out.println("Cafe seleccionado: " + tipoVaso);
                break;
            case "coldbrew":
                this.gramosCafe = 25;
                System.out.println("Cafe seleccionado: " + tipoVaso);
                break;
            case "expresso":
                this.gramosCafe = 30;
                System.out.println("Cafe seleccionado: " + tipoVaso);
                break;
            default:
                System.out.println("Tipo de vaso NO valido");
                break;
        }
        return tipoVaso;
    }

    public int calcularPrecio (int gramosCafe){
        return gramosCafe * 400;
    }

    // SETTERS
    public void setGramosCafe(int gramosCafe) {
        this.gramosCafe = gramosCafe;
    }

    public void setTipoVaso(String tipoVaso) {
        this.tipoVaso = tipoVaso;
    }

    // GETTERS
    public String getTipoVaso() {
        return tipoVaso;
    }

    public int getGramosCafe() {
        return this.gramosCafe;
    }
}
