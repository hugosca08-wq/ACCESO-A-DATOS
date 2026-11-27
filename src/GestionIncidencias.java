import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class GestionIncidencias {

    private static final String RUTA_ORIGEN = "C:/GestionEmpresa/incidencias.txt";
    private static final String RUTA_URGENTES = "C:/GestionEmpresa/incidencias_urgentes.txt";
    private static final int TAMANIO_REGISTRO = 112;
    private static final String RUTA_FICHERO = "C:/GestionEmpresa/incidencias_index.dat";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Iniciando Gestion Incidencias");
        System.out.println("-------------Menú----------");
        System.out.println("1- Gestión de Directorio y Auditoría");
        System.out.println("2- Procesamiento Secuencial con Búfer");
        System.out.println("3- Acceso Aleatorio y Búsqueda Directa");
        System.out.println("0- Salir");
        int opcion;
        System.out.println("Ingrese una opcion: ");
        opcion = sc.nextInt();
        switch (opcion) {
            case 1 -> GestionDirectorioAuditoria();
            case 2 -> ProcesamientoSecuencialBufer();
            case 3 -> AccesoAleatorioBusquedaDirecta();
        }
    }

    private static void AccesoAleatorioBusquedaDirecta() {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el número de registro que deseas consultar: ");
        int numeroRegistro = teclado.nextInt();

        try (RandomAccessFile archivo = new RandomAccessFile(RUTA_FICHERO, "r")) {

            long numeroRegistros = archivo.length() / TAMANIO_REGISTRO;

            if (numeroRegistro < 0 || numeroRegistro >= numeroRegistros) {
                System.out.println("El registro solicitado no existe.");
                return;
            }

            long posicion = (long) numeroRegistro * TAMANIO_REGISTRO;

            archivo.seek(posicion);

            int id = archivo.readInt();

            char[] descripcionCaracteres = new char[50];

            for (int i = 0; i < descripcionCaracteres.length; i++) {
                descripcionCaracteres[i] = archivo.readChar();
            }

            String descripcion = new String(descripcionCaracteres).trim();

            long fecha = archivo.readLong();

            System.out.println();
            System.out.println("===== REGISTRO CONSULTADO =====");
            System.out.println("Número de registro: " + numeroRegistro);
            System.out.println("ID: " + id);
            System.out.println("Descripción: " + descripcion);
            System.out.println("Fecha: " + fecha);
            System.out.println("===============================");

        } catch (IOException e) {
            System.out.println("Error al consultar el fichero: " + e.getMessage());
        }
    }

    private static void ProcesamientoSecuencialBufer() {
        File carpeta = new File("C:/GestionEmpresa");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(RUTA_ORIGEN)))) {
            pw.println("ID_INCIDENCIA;DEPARTAMENTO;PRIORIDAD;DESCRIPCION");
            pw.println("101;Sistemas;ALTA;Servidor de base de datos caído");
            pw.println("102;Desarrollo;MEDIA;Error en formulario de Login");
            pw.println("103;Sistemas;BAJA;Sustitución de ratón estropeado");
            pw.println("104;RRHH;ALTA;Fallo de red en planta 2");
            pw.println("105;Desarrollo;ALTA;Fuga de memoria en API REST");
            System.out.println("Fichero incidencias.txt creado.");
        } catch (IOException e) {
            System.err.println("Error al escribir: " + e.getMessage());
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(RUTA_ORIGEN));
             PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(RUTA_URGENTES)))) {

            String linea;
            boolean primeraLinea = true;

            while ((linea = br.readLine()) != null) {
                if (primeraLinea) {
                    pw.println(linea);
                    primeraLinea = false;
                    continue;
                }

                String[] campos = linea.split(";");
                if (campos.length >= 3 && campos[2].equalsIgnoreCase("ALTA")) {
                    pw.println(linea);
                }
            }
            System.out.println("Fichero incidencias_urgentes.txt generado.");

        } catch (IOException e) {
            System.err.println("Error al leer/escribir: " + e.getMessage());
        }
    }

    private static void GestionDirectorioAuditoria() {
        File directorio = new File("C:/GestionEmpresa/");
        if (!directorio.exists()) {
            if (directorio.mkdir()) {
                System.out.println("Carpeta creada correctamente.");
            } else {
                System.out.println("Error al crear la carpeta.");
                return;
            }
        } else {
            System.out.println("La carpeta ya existe.");
        }
        File archivo = new File("C:/GestionEmpresa/incidencias.txt");
        if (archivo.exists()) {
            System.out.println("El archivo incidencias.txt existe.");
            String permisos = "";
            if (archivo.canRead()) {
                permisos += "r";
            } else {
                permisos += "-";
            }
            if (archivo.canWrite()) {
                permisos += "w";
            } else {
                permisos += "-";
            }
            if (archivo.canExecute()) {
                permisos += "x";
            } else {
                permisos += "-";
            }
            System.out.println("Tienes estos permisos: " + permisos + " sobre este archivo, " + archivo);
            long tamaño = archivo.length();
            System.out.println("Tamaño: " + tamaño + " bytes");
            long fechaModificacion = archivo.lastModified();
            Date fecha = new Date(fechaModificacion);
            SimpleDateFormat formato =
                    new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            String fechaFormateada = formato.format(fecha);
            System.out.println("Última modificación: " + fechaFormateada);
        } else {
            System.out.println("El archivo incidencias.txt no existe.");
        }
    }
}