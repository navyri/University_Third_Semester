public class Main {
    public static void main(String[] args) {

        Biblioteca biblio = new Biblioteca();

        Libro librito = new Libro("Dross", false, "Mi libro", 1, 2000);
        Libro libroso = new Libro("Hola soy German", true, "Chupa el perro", 2, 2012);

        Revista revistita = new Revista(5, "Top animes", 10, 2020);
        Revista revistota = new Revista(4, "Como ser buen programador sin morir en el intento", 25, 2025);

        biblio.listarTodosLosMateriales();
        biblio.prestarLibro("Mi libro");
        biblio.prestarLibro("Mi libro");



    }
}
