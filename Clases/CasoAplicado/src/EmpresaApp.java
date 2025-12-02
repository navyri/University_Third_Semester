import com.rrhh.personas.Empleado;
import com.rrhh.personas.Gerente;

public class EmpresaApp {
    public static void main(String[] args) {

        Empleado objEmpleado = new Empleado(4735, "Navy", 47000, "Vtuber pendeja jijija");
        System.out.println("El salario de " + objEmpleado.getNombre() + " es de $" + objEmpleado.calcularSalarioNeto());

        Gerente objGerente = new Gerente(8369, "Tilino", 74000, "Gerente, duh", 5000);
        System.out.println("El salario de " + objGerente.getNombre() + " es de $" + objGerente.calcularSalarioNeto());

    }
}
