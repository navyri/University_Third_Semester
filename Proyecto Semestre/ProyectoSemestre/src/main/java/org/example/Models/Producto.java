package org.example.Models;

import java.util.Date;
import java.util.UUID;

public class Producto {

    // ATRIBUTOS
    private UUID id;
    private String nombre;
    private String descripcion;
    private double precio;
    private int stock;
    private Date fechaLanzamiento;
    private Categoria categoria;

    // CONSTRUCTOR
    public Producto(UUID id, String nombre, String descripcion, double precio, int stock, Date fechaLanzamiento, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.fechaLanzamiento = fechaLanzamiento;
        this.stock = stock;
        this.fechaLanzamiento = fechaLanzamiento;
        this.categoria = categoria;
    }

    // GETTERS & SETTERS

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

}

