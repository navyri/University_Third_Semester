package Figuras;

// CLASE ABSTRACTA
// No se deja instanciar en el main
public abstract class Figura {

    double lado, base, radio;
    String color;

    public Figura(String color){
        this.color = color;
    }

    public String getColor(){
        return this.color;
    }

    public abstract double calcularArea();

}
