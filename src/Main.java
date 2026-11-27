import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;
        String ruta;

        do {
            System.out.println("===== MENU DE DIRECTORIOS =====");
            System.out.println("1. Mostrar info (actividad1)");
            System.out.println("2. Crear nuevo directorio");
            System.out.println("3. Renombrar un directorio");
            System.out.println("4. Borrar un directorio");
            System.out.println("5. Salir del menu");
            System.out.print("Selecciona una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("Indica la ruta del fichero o directorio");
                    ruta = sc.nextLine();
                    opcion1(ruta);
                    break;

                case 2:
                    opcion2(sc);

                    break;

                case 3:
                    opcion3(sc);
                    break;

                case 4:
                    opcion4(sc);

                    break;

                case 5:
                    System.out.println("Saliendo del menu...");
                    break;

                default:
                    System.out.println("Opcion no valida. Intentalo de nuevo.");
            }

        } while (opcion != 5);

        sc.close();
    }
    public static void opcion1(String ruta) {}
    public static void opcion2(Scanner sc) {}
    public static void opcion3(Scanner sc) {}
    public static void opcion4(Scanner sc) {}

}
