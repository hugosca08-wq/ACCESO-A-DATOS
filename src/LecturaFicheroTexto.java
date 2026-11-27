import java.io.*;
import java.util.Scanner;

public class LecturaFicheroTexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
        System.out.println("Ingresa la ruta de un archivo de texto: ");
        String ruta = sc.nextLine();
        File f = new File(ruta);
        System.out.println("Ingresa el texto que desea buscar en el archivo: ");
        String texto = sc.nextLine();

        int contadorLineas = 0;



            FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr);
            String linea = "";
            while ((linea = br.readLine()) != null) {
                linea = linea.toLowerCase();
                contadorLineas++;
                if (linea.contains(texto)) {
                    System.out.println(linea);
                    System.out.println("el texto esta en la linea " + contadorLineas);
                }
            }

            br.close();


        } catch (FileNotFoundException e) {
            System.out.println("No se encontro el archivo o no existe");
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
