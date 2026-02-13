import java.util.ArrayList;
public class Mostrar {

    public void mostrar(ArrayList<String> frases) {
        for(String linea : frases){
            String[] partes = linea.split(",");

            for (String frase : partes) {
                System.out.println(frase);
            }
        }
    }
}

