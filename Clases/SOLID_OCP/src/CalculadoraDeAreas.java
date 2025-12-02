public class CalculadoraDeAreas {

    public double sumarAreas(Figuras[] Figuras) {
        double areaTotal = 0;
        for (Figuras figura : Figuras){
            areaTotal += figura.CalcularArea();
        }
        return areaTotal;
    }

}
