package com.rrhh.departamentos;

import com.rrhh.personas.Empleado;

public class DepartamentoRRHH {

    //METODO
    public void mostrarDetallesEmpleado(Empleado empleado){
        System.out.println(empleado.getId() + " " + empleado.getNombre() + " " + empleado.getPuesto() + " " + empleado.calcularSalarioNeto());
    }

    public void promoverEmpleado(Empleado empleado, String nuevoPuesto){
        empleado.setPuesto(nuevoPuesto);
        System.out.println("El empleado " + empleado.getNombre() + " con el id " + empleado.getId() + "  ha sido promovido a " + empleado.getPuesto());
    }

}
