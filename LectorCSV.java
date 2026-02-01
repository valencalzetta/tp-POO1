import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LectorCSV { 

    public static List<List<String>> lectorArchivo(String archivoCSV) {
        List<List<String>> datosArchivo = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivoCSV))) {
            String linea;
            boolean primeraLinea = true;

            while ((linea = br.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue; 
                }

                String[] datos = linea.split(",");
                List<String> datosLinea = new ArrayList<>();
                
                for (String dato : datos) {
                    datosLinea.add(dato.trim()); 
                }

                datosArchivo.add(datosLinea);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return datosArchivo;
    }
}

