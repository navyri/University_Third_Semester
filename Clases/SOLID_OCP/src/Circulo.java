public class Circulo implements Figuras {
    public double radio;

    @Override
    public double CalcularArea(){
        return Math.PI * radio * radio;
    }

    // CONSTRUCTOR
    public Circulo(double radio) {
        this.radio = radio;
    }
}
