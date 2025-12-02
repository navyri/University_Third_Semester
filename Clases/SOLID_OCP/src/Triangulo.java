public class Triangulo implements Figuras{
    public double base;
    public double altura;

    @Override
    public double CalcularArea(){
        return base * altura / 2;
    }

    // CONSTRUCTOR
    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
}

