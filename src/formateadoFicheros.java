import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class formateadoFicheros {

    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            try {
                PrintWriter escritor = new PrintWriter("C:/Users/alumno/Desktop/archivoProducto.txt");

                String nombre = "Fruta";
                int cantidad = 564;
                double precio = 5.99;

                escritor.println("Producto\tCantidad\tPrecio");
                escritor.println("--------------------------------");
                escritor.printf("%s\t\t%d\t\t%.2f%n", nombre, cantidad, precio);

                escritor.close();

                System.out.println("Archivo creado correctamente.");

            } catch (FileNotFoundException e) {
                System.out.println("Error al crear el archivo.");
            }

            sc.close();
        }
}
