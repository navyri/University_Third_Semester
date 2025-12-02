package org.example.Models;

import java.util.Date;

public class Duenia {

    // ATRIBUTOS
    private String claveMaestra;
    private Date fechaCoronacion;

    // CONSTRUCTOR
    public Duenia(String claveMaestra, Date fechaCoronacion) {
        this.claveMaestra = claveMaestra;
        this.fechaCoronacion = fechaCoronacion;
    }

    // GETTERS & SETTERS
    public String getClaveMaestra() {
        return claveMaestra;
    }

    public void setClaveMaestra(String claveMaestra) {
        this.claveMaestra = claveMaestra;
    }

    public Date getFechaCoronacion() {
        return fechaCoronacion;
    }

    public void setFechaCoronacion(Date fechaCoronacion) {
        this.fechaCoronacion = fechaCoronacion;
    }
}
