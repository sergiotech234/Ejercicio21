import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Lector lector = new Lector();
        Mostrar mostrador = new Mostrar();

        ArrayList<String> frases = lector.leer("frases.txt");
        mostrador.mostrar(frases);
    }
}
