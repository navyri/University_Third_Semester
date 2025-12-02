package org.example.Models;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class RegistroEsclavos {

    // ATRIBUTOS
    private Date ultimoAcceso;
    private String nivelCifrado;
    private List<TrabajadorEsclavisado> trabajadorEsclavisadoList;

    // CONSTRUCTOR
    public RegistroEsclavos(Date ultimoAcceso, String nivelCifrado) {
        this.ultimoAcceso = ultimoAcceso;
        this.nivelCifrado = nivelCifrado;
        this.trabajadorEsclavisadoList=new ArrayList<>();
    }

    // GETTERS & SETTERS
    public Date getUltimoAcceso() {
        return ultimoAcceso;
    }

    public void setUltimoAcceso(Date ultimoAcceso) {
        this.ultimoAcceso = ultimoAcceso;
    }

    public String getNivelCifrado() {
        return nivelCifrado;
    }

    public void setNivelCifrado(String nivelCifrado) {
        this.nivelCifrado = nivelCifrado;
    }
}

