public class Main {
    public static void main(String[] args) {

        AlVuelo a320 = new Avion();
        a320.volar();
        a320.aterrizar();

        a320 = new Brayan();
        a320.volar();


    }
}
