import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class LectorArchivo {

    public static Fabrica cargarFabrica(String nombreArchivo) {
        
        ArrayList<Maquina> maquinas = new ArrayList<Maquina>();
        int piezasTotales = 0;

        try {
            File archivo = new File(nombreArchivo);
            Scanner lector = new Scanner(archivo);

            if (lector.hasNextLine()) {
                // Primera línea: cantidad total de piezas
                piezasTotales = Integer.parseInt(lector.nextLine().trim());
            }

            // Resto de las líneas: máquinas
            while (lector.hasNextLine()) {
                String linea = lector.nextLine().trim();
                if (linea.isEmpty()) {
                    continue; // ignorar líneas vacías
                }

                // Ejemplo: "M1,7"
                String[] partes = linea.split(",");
                if (partes.length == 2) {
                    String nombre = partes[0].trim();
                    int piezas = Integer.parseInt(partes[1].trim());
                    maquinas.add(new Maquina(nombre, piezas));
                } else {
                    System.out.println("Línea ignorada por formato incorrecto: " + linea);
                }
            }

            lector.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: no se encontró el archivo " + nombreArchivo);
            return null;
        } catch (NumberFormatException e) {
            System.out.println("Error: formato numérico inválido en el archivo.");
            return null;
        }

        // Devolver la fábrica cargada
        return new Fabrica(piezasTotales, maquinas);
    }
}
