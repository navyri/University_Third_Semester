package org.example.Models;

import java.util.Date;
import java.util.UUID;

public class AdministradorContenido extends Usuario {

    // ATRIBUTOS
    private String permisosEdicion;

    // CONSTRUCTOR
    public AdministradorContenido(UUID id, String nombre, String email, String passwordHash, String rol, Date fechaRegistro, boolean estadoCuenta, String permisosEdicion) {
        super(id, nombre, email, passwordHash, rol, fechaRegistro, estadoCuenta);
        this.permisosEdicion = permisosEdicion;
    }

    // GETTERS & SETTERS
    public String getPermisosEdicion() {
        return permisosEdicion;
    }

    public void setPermisosEdicion(String permisosEdicion) {
        this.permisosEdicion = permisosEdicion;
    }

    // METODOS
    public void agregarProducto(Producto producto) {
        // Lógica para agregar un producto
    }

    public void eliminarProducto(Producto producto) {
        // Lógica para eliminar un producto
    }

    public void actualizarProducto(Producto producto) {
        // Lógica para actualizar un producto
    }

    public void gestionarCategorias(Categoria categoria) {
        // Lógica para gestionar categorías
    }

}