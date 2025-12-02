<p align='center'>
    <img 
        src="https://capsule-render.vercel.app/api?type=waving&height=200&color=80354A&text=Sistema%20de%20Gestion%20de%20Empleados&fontColor=FFFFFF&fontSize=50&fontAlignY=38"
    />
</p>

# Especificaciones del Proyecto

- **Clase Base** `Empleado`:
    - Debe tener un **`id`** (entero) y un **`nombre`** (String).  
      *Estos atributos deben ser* `privados` *para asegurar la encapsulación y la inmutabilidad de la información de identificación básica.*
    - Debe tener un **`salarioBase`** (double).  
      *Este atributo debe ser* `protegido`, *ya que las subclases (como `Gerente`) podrían necesitar accederlo directamente para cálculos específicos, pero no debería ser accesible fuera de la jerarquía de herencia o del mismo paquete.*
    - Debe tener un **`puesto`** (String).  
      *Este atributo puede ser* `público`, *ya que es una descripción general que no requiere validación compleja y podría ser leída por cualquier parte del sistema.*
    - Implementa un **constructor** que inicialice `id`, `nombre`, `salarioBase` y `puesto`.
    - Implementa **getters** (`public`) para `id`, `nombre`, `salarioBase` y `puesto`.
    - Implementa un **setter** (`public`) para `puesto` (*permite cambiar el puesto del empleado*).
    - Crea un método **público** `calcularSalarioNeto()` que devuelva el `salarioBase`.  
      *Por ahora, asumiremos que no hay deducciones, pero esto podría cambiar en el futuro.*
    - Crea un método **privado** `generarReporteInterno()` que imprima una cadena con el `id` y `nombre` del empleado.  
      *Este método solo debería ser usado internamente por la clase* `Empleado`.

- **Subclase** `Gerente`:
    - Debe heredar de `Empleado`.
    - Debe tener un atributo **`bonoAnual`** (`double`) que sea `privado`.
    - Implementa un **constructor** que inicialice los atributos de `Empleado` y también `bonoAnual`.
    - Implementa un **getter** (`public`) y un **setter** (`public`) para `bonoAnual`.
    - **Sobrescribe** el método `calcularSalarioNeto()` para que, además del `salarioBase`, incluya un porcentaje del `bonoAnual`.  
      *Por ejemplo, el 10% del bono anual se suma al salario base. Para ello, el método sobrescrito en `Gerente` necesitará acceder al `salarioBase` del `Empleado` (recuerda que es `protected`).*

- **Clase** `DepartamentoRRHH`:
    - Esta clase estará en un **paquete diferente** al de `Empleado` y `Gerente` (simulando un módulo separado).
    - Crea un método **público** `mostrarDetallesEmpleado(Empleado empleado)` que reciba un objeto `Empleado` y muestre su `id`, `nombre`, `puesto` y el `salarioNeto` usando los getters correspondientes.
    - Crea un método **público** `promoverEmpleado(Empleado empleado, String nuevoPuesto)` que utilice el setter de `puesto` de la clase `Empleado`.

- **Clase Principal** `EmpresaApp`:
    - Crea una clase `EmpresaApp` con un método `main`.
    - Instancia al menos un objeto `Empleado` y un objeto `Gerente`.
    - Demuestra el uso de los **getters** y **setters** públicos.
    - Muestra cómo el método `calcularSalarioNeto()` se comporta de forma diferente para `Empleado` y `Gerente` (*debido a la sobrescritura*).
    - Demuestra un **intento fallido de acceso** a un atributo `private` desde fuera de la clase.
    - Demuestra un **intento fallido de acceso** a un atributo `protected` desde la clase `EmpresaApp` (*ya que no es una subclase ni está en el mismo paquete que* `Empleado`).
    - Utiliza la clase `DepartamentoRRHH` para interactuar con los objetos `Empleado` y `Gerente`, mostrando la comunicación entre **paquetes**.
