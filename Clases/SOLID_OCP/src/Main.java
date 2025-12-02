public class Main {
    public static void main(String[] args) {

        Figuras rectangulo = new Rectangulo(10, 5);
        Figuras circulo = new Circulo(6);
        Figuras triangulo = new Triangulo(10, 5);

        Figuras[] misFiguras = {rectangulo, circulo, triangulo};

        CalculadoraDeAreas calcular = new CalculadoraDeAreas();
        double sumatoria = calcular.sumarAreas(misFiguras);
        System.out.println("-  Total de las areas: " + sumatoria);
    }
}
