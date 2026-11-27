import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Scanner;
import java.util.Date;
public class EjerciciosDirectorios {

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
        public static void opcion1(String ruta){
            File f = new File(ruta);

            if (f.exists()) {

                if (f.isFile()) {
                    System.out.println("Es un fichero.");
                } else if (f.isDirectory()) {
                    System.out.println("Es un directorio.");
                }

                if (f.canRead()) {
                    System.out.println("Tiene permisos de lectura.");
                } else {
                    System.out.println("No tiene permisos de lectura.");
                }
                if (f.canWrite()) {
                    System.out.println("Tiene permisos de escritura.");
                } else {
                    System.out.println("No tiene permisos de escritura.");
                }
                if (f.canExecute()) {
                    System.out.println("Tiene permisos de ejecuccion.");
                } else {
                    System.out.println("No tiene permisos de ejecuccion.");
                }


                Date fecha = new Date(f.lastModified());
                SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

                System.out.println("Ultima modificacion: " + formato.format(fecha));

            } else {
                System.out.println("El fichero o directorio no existe.");
            }

        }
        public static void opcion2(Scanner sc){
            System.out.print("Introduce la ruta del nuevo directorio: ");
            String ruta = sc.nextLine();

            File directorio = new File(ruta);

            if (directorio.mkdir()) {
                System.out.println("Directorio creado correctamente.");
             } else {
                System.out.println("No se pudo crear el directorio.");
                }
            
        }
        public static void opcion3(Scanner sc){
            System.out.print("Introduce la ruta actual del directorio: ");
            String rutaActual = sc.nextLine();

            System.out.print("Introduce la nueva ruta del directorio: ");
            String rutaNueva = sc.nextLine();

            File actual = new File(rutaActual);
            File nuevo = new File(rutaNueva);

            if (actual.renameTo(nuevo)) {
               System.out.println("Directorio renombrado correctamente.");
               } else {
                  System.out.println("No se pudo renombrar el directorio.");
                  }
            
        }
        public static void opcion4(Scanner sc){
            System.out.print("Introduce la ruta del directorio que quieres borrar: ");
             String borrarRuta = sc.nextLine();

             File borrar = new File(borrarRuta);

             if (borrar.delete()) {
                 System.out.println("Directorio borrado correctamente.");
             } else {
                 System.out.println("No se pudo borrar el directorio.");
                 }
            
        }


}
