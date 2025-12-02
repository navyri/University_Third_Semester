package org.example.Models;

import java.util.UUID;

public class DesarrolladorProducto extends Usuario {

    // ATRIBUTOS
    private String especialidad;

    // CONSTRUCTOR
    public DesarrolladorProducto(UUID id, String nombre, String email, String passwordHash, String rol, java.util.Date fechaRegistro, boolean estadoCuenta, String especialidad) {
        super(id,nombre,email,passwordHash,rol,fechaRegistro,estadoCuenta);
        this.especialidad = especialidad;
    }

    // GETTERS & SETTERS
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
