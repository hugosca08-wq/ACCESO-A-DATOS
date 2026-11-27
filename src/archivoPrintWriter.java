
import java.io.PrintWriter;
import java.io.FileNotFoundException;

    public class archivoPrintWriter {
        public static void main(String[] args) {

            try {
                PrintWriter escritor = new PrintWriter("C:/Users/alumno/Desktop/archivoPrintWriter.txt");

                escritor.println("Número\tCuadrado");
                escritor.println("----------------");

                for (int i = 1; i <= 30; i++) {
                    escritor.printf("%d\t\t%d%n", i, i * i);
                }

                escritor.close();

                System.out.println("Archivo creado correctamente.");

            } catch (FileNotFoundException e) {
                System.out.println("Error al crear el archivo.");
            }
        }
    }

