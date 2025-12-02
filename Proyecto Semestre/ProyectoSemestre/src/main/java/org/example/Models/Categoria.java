package org.example.Models;

import java.util.UUID;
import java.util.List;

public class Categoria {

    // ATRIBUTOS
    private UUID id;
    private String nombre;
    private String descripcion;
    private  List<Producto> producto;

    // CONSTRUCTOR
    public Categoria(UUID id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        //Es una sugerencia, yo lo habia pensado como que cuando creen el objeto de pueda mandar los objetos
        //this.producto=new ArrayList<>();
    }

    // METODOS
    public void agregarProducto(Producto p) {
        producto.add(p);
    }

    public void eliminarProducto(Producto p) {
        producto.remove(p);
    }

    // GETTERS & SETTERS
    public List<Producto> getProducto() {
        return producto;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return this.id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

}

