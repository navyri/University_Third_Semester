package com.animal.mamiferos;
import com.animal.general.Animal; // Importacion para la extension (herencia)

public class Perro extends Animal {

    private String color;

    public void mostrarInformacion(){
        System.out.println("El perro come: " + this.tipoDeAlimentacion);
        this.dormir();
    }

}
