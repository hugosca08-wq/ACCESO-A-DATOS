import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class AccesoAleatorio {
    public static void main(String[] args) {

        new File("C:\\Users\\alumno\\Desktop").mkdirs(); // crea la carpeta si no existe

        try (RandomAccessFile raf = new RandomAccessFile("C:/ActividadesAD/numeros.dat", "rw")) {

            raf.setLength(0); // vacía el fichero para empezar de cero

            // 1. Escribir 5 números
            raf.writeInt(10);
            raf.writeInt(20);
            raf.writeInt(30);
            raf.writeInt(40);
            raf.writeInt(50);

            // 2. Leer directamente el tercer número (posición 2)
            raf.seek(2 * 4);
            System.out.println("Tercer número: " + raf.readInt()); // 30

            // 3. Modificar el segundo número (posición 1)
            raf.seek(1 * 4);
            raf.writeInt(99);

            // 4. Añadir un número al final
            raf.seek(raf.length());
            raf.writeInt(60);

            // 5. Leer todo el fichero
            raf.seek(0);
            while (raf.getFilePointer() < raf.length()) {
                System.out.println(raf.readInt());
            }

            // 6. Borrar el tercer número (posición 2)
            int posBorrar = 2;
            long total = raf.length() / 4; // número de enteros en el fichero

            for (long i = posBorrar; i < total - 1; i++) {
                raf.seek((i + 1) * 4);
                int siguiente = raf.readInt(); // leer el siguiente número

                raf.seek(i * 4);
                raf.writeInt(siguiente); // escribirlo en la posición actual
            }

            raf.setLength((total - 1) * 4); // acortar el fichero (quita el último)

// Mostrar el resultado
            System.out.println("--- Después de borrar ---");
            raf.seek(0);
            while (raf.getFilePointer() < raf.length()) {
                System.out.println(raf.readInt());
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}