public class Main {

    public static void main(String[] args) {

        Gustavo cerdito = new Gustavo();
        cerdito.nombre = "Tavito";
        cerdito.comer();
        cerdito.hacerSonido();

        Zeus gato = new Zeus();
        gato.hacerSonido();
        gato.toString();

//        // Aplicacion del Super
//        Carros obj_carro = new Carros("Toyota", 2020, 4);
//        obj_carro.encender();

        Persona obj_persona = new Persona("Navy", "ver anime");
        System.out.println(obj_persona);


    }

}
