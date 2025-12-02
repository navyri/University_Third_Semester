public class Persona {

    // ATRIBUTOS
    String nombre;
    int edad;
    int salario;
    String pais;
    String actividadEconomica;

    public Persona() {
        this.nombre = "Desconocido";
        this.edad = 0;
        this.pais = "N/A";
    }

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.saludar();
    }

    public Persona(String nombre, int edad, int salario){
        // Constructor para el proceso de abrir una cuenta de Ahorros
        this(nombre, edad);
        this.salario = salario;
        this.actividadEconomica = "N/A";
        int intencion = this.intencionDeCuenta();
        this.crearCuenta(intencion);
    }

    public Persona(String nombre, int edad, String actividadEconomica) {
        // Constructor para el proceso de abrir una cuenta de Ahorros
        this(nombre, edad);
        this.actividadEconomica = actividadEconomica;
        this.salario = -1;
        int intencion = this.intencionDeCuenta();
        this.crearCuenta(intencion);
    }

    public void saludar(){
        String nombre = "Navy";
        int edad = 20;
        System.out.println("Bienvenid@ " + this.nombre);
    }

    public void saludar(String complemento, int e) {
        System.out.println(complemento + this.nombre + " y mi pais de origen es " + this.pais);
    }

    public void saludar(int e, String complemento){
        System.out.println(complemento + this.nombre + " y naci en ña cuidad de " + this.pais);
    }

    public int intencionDeCuenta(){
        return (this.actividadEconomica == "N/A") ? 1 : 2;
    }

    private void crearCuenta (int i){
        if (i == 1) {
            System.out.println("Creando tarjeta de credito");
            double monto_tarjeta = this.salario * 1.2;

            System.out.println("Podemos aprobarle un  monton de hasta $" + monto_tarjeta);

        } else {
            System.out.println("Creando una cuenta de ahorros");
        }
    }

}
