import java.io.*;

public class ProcesamientoSecuencial {

    private static final String RUTA_ORIGEN = "C:/GestionEmpresa/incidencias.txt";
    private static final String RUTA_URGENTES = "C:/GestionEmpresa/incidencias_urgentes.txt";

    public static void main(String[] args) {
        crearFicheroIncidencias();
        filtrarUrgentes();
    }

    private static void crearFicheroIncidencias() {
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
        }
    }

    private static void filtrarUrgentes() {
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
}