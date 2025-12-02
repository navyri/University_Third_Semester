public class Calculadora {

    // ATRIBUTOS
    public int numeroUno;
    public int numeroDos;
    public int contador;
    public Persona quienUsaCalculadora;

    // Nivel de acceso + nombre clase + parentesis + llave (Creacion de metodo - Constructor)
    // Entre los parentesis se reciben los argumentos
    public Calculadora(int n1, int n2) {
        // this = acceder especificamente al atributo de la clase
        this.numeroUno = n1;
        this.numeroDos = n2;
        this.contador = 0;
        this.quienUsaCalculadora = new Persona();
    }

    // METODOS
    // No recibe argumentos, solo retorna
    public int restar() {
        return this.numeroUno - this.numeroDos;
    }

    public int sumar() {
        int sumar = this.numeroUno + this.numeroDos;
        return sumar;
    }

    public double dividir(){
        // return (double) this.numeroUno / this.numeroDos; // Casteo (va a la clase)
        // return (this.numeroDos != 0) ? (double) this.numeroUno / this.numeroDos : 0;

        // ? = entonces | : = igual a | TERNARIOS!!
        double resultado = (this.numeroDos != 0) ? (double) this.numeroUno / this.numeroDos : 0;
        return resultado;
    }

    public void multiplicar() {
        System.out.println("El resultado de la multiplicacion es: " + this.numeroUno * this.numeroDos);
    }

    public int contar(){
        this.contador += 1;
        return contador;
    }

    public void exponenciacion() {
        System.out.println("La potencia del primer numero es: " + Math.pow(this.numeroUno, 2) + " y la del segundo es: " + Math.pow(this.numeroDos, 2));
    }

    public int elevar(){
        return this.numeroUno * numeroUno;
    }
}
