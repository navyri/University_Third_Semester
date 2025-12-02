package com.rrhh.personas;

public class Gerente extends Empleado {

    private double bonoActual;

    // CONSTRUCTOR
    public Gerente(int id, String nombre, double salarioBase, String puesto, double bonoActual){
        super(id, nombre, salarioBase, puesto);
        this.bonoActual = bonoActual;
    }

    // GETTER
    public double getBonoActual() {
        return this.bonoActual;
    }

    // SETTERS
    public void setBonoActual(double bonoActual) {
        this.bonoActual = bonoActual;
    }

    @Override
    public double calcularSalarioNeto(){
        return getSalarioBase() + bonoActual;
    }


}
