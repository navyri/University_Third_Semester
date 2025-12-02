package org.example.Models;

import java.util.ArrayList;

public class Cliente {

    // ATRIBUTOS
    private String direccionEnvio;
    private String telefono;
    private MetodoPago[] metodoPagos;
    private Carrito carrito;

    // CONSTRUCTOR
    public Cliente(String direccionEnvio, String telefono, MetodoPago[] metodoPagos, Carrito carrito) {
        this.direccionEnvio = direccionEnvio;
        this.telefono = telefono;
        this.metodoPagos = metodoPagos;
        this.carrito = new Carrito();
    }

    // METODOS
    public void MostarCarrito(){

    }

    // GETTERS & SETTERS
    public String getDireccionEnvio(){
        return this.direccionEnvio;
    }
    public void setDireccionEnvio(){
    }

}
