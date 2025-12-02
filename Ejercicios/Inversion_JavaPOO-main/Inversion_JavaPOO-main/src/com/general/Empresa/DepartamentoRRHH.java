package com.general.Empresa;

import com.general.Ejercicio.Empleado;
import com.general.Ejercicio.Gerente;

public class DepartamentoRRHH {
    public void mostrarDetallesEmpleado(Empleado empleado){
        System.out.println(empleado.getId() +" "+empleado.getNombre()
        + " "+ empleado.getPuesto() + " "+ empleado.calcularSalrioNeto() );
    }

    public void promoverEmpleado(Empleado empleado, String nuevoPuesto){
        empleado.setPuesto(nuevoPuesto);
        System.out.println("El empleado "+empleado.getNombre()+ " logro obtener un ascenso a"+ empleado.getPuesto());
    }
}

class EmpresaApp {
    public static void main(String[] args) {
        Empleado empleado1 = new Empleado("4753","Navy",20000,"Administradora");
        System.out.println(empleado1.calcularSalrioNeto());
        System.out.println(" ");
        Gerente gerente1= new Gerente("6789","David",20000,"Gerente", 50000);
        System.out.println(gerente1.calcularSalrioNeto());
    }
}