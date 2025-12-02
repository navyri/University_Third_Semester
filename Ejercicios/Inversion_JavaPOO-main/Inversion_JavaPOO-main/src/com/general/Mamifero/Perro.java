package com.general.Mamifero;

import com.general.General.Animal;

public class Perro extends Animal {

    public void mostrarInfo(){
        System.out.println("el perro come: "+this.tipoAlimentacion);
        this.dormir();
    }
}
