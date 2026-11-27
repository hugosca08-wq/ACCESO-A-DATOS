import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LecturaCSV {
    public static void main(String[] args) {
        List<producto> productos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("C:/ActividadesAD/productos.csv"))) {
            String linea;
            while ((linea = br.readLine()) != null) {

                if (linea.isBlank()) {
                    continue;
                }
                String[] c = linea.split(";", -1);

                if (c.length != 3) {
                    System.out.println("Línea ignorada (campos incorrectos): " + linea);
                    continue;
                }
                try {
                    Integer cod = c[0].isEmpty() ? null : Integer.parseInt(c[0]);
                    String descr = c[1].isEmpty() ? null : c[1];
                    Double prUnit = c[2].isEmpty() ? null : Double.parseDouble(c[2]);
                    productos.add(new producto (cod, descr, prUnit));
                    

                } catch (NumberFormatException e) {
                    System.out.println("Línea ignorada (número incorrecto): " + linea);
                }
            }
        } catch (IOException e) {
            System.out.println("Error de lectura: " + e.getMessage());
        }

        for (producto p : productos) {
            System.out.println(p);
        }
    }
}