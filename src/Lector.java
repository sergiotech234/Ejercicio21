import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Lector {

    public ArrayList<String> leer(String frase) {
        ArrayList<String> lineas = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(frase));
            String linea;

            while ((linea = br.readLine()) != null) {
                lineas.add(linea);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
        }

        return lineas;
    }
}
