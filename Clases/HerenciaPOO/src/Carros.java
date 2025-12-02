public class Carros extends Vehiculo {
    int cantidadRuedas;

    public Carros(String marca, int modelo, int cantidadRuedas){
        // Se llama de primeros los valores de la clase padre (no puede existir el hijo sin el padre)
        super(marca, modelo); // Referente a la herencia de parte de la clase padre Vehiculo
        this.cantidadRuedas = 4;
    }

    public void encender(){
        System.out.println("Carro encendido: " + this.marca + " " + this.modelo);
    }

}
