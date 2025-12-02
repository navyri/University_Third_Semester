package com.rrhh.personas;

public class Empleado {

    private int id;
    private String nombre;
    protected double salarioBase;
    public String puesto;


    // CONSTRUCTOR
    public Empleado(int id, String nombre, double salarioBase, String puesto){
        this.id = id;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
        this.puesto = puesto;
    }

    // GETTERS
    public int getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getSalarioBase() {
        return this.salarioBase;
    }

    public String getPuesto() {
        return this.puesto;
    }


    // SETTERS
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    // METODO
    public double calcularSalarioNeto(){
        return salarioBase;
    }

    private String generarReporteInterno(){
        return this.id + " " + this.nombre;
    }


}
