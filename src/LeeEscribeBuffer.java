import java.io.*;

public class LeeEscribeBuffer {
    public static void main(String[] args) {
        try (BufferedReader inputStream = new BufferedReader(new FileReader("C:/Users/alumno/Desktop/entrada.txt"));
             PrintWriter outputStream = new PrintWriter(new BufferedWriter(new FileWriter("C:/Users/alumno/Desktop/salida.txt")))) {
            String linea;
            while ((linea = inputStream.readLine()) != null) {
                outputStream.println(linea);
            }
        } catch (FileNotFoundException fnfEx) {
            System.out.println("No se pudo abrir el archivo de entrada/salida: " + fnfEx.getMessage());
        } catch (IOException ioEx) {
            System.out.println("Error de lectura/escritura: " + ioEx.getMessage());
        } finally {
            System.out.println("Fin del proceso de copia");
        }
    }
}
