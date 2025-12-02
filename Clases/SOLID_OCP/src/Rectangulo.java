public class Rectangulo implements Figuras {
    public double base;
    public double altura;

    @Override
    public double CalcularArea(){
        return base * altura;
    }

    // CONSTRUCTOR
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
}
