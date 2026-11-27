import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class escribeFicheroCSV {
    public static void main(String[] args) {
        var lProd = new ArrayList<producto>();
        lProd.add(new producto (5, "LÁPIZ", 0.62));
        lProd.add(new producto (8, "BOLI", 0.85));
        lProd.add(new producto (10, "CUADERNO", 3.40));
        lProd.add(new producto (null, "TINTA", 0.62));
        lProd.add(new producto (8, null, 0.85));
        lProd.add(new producto (10, "BLOC", null));

        String nomFich = "C:/ActividadesAD/productos.csv";
        String separador = ";";

        try (var bw = new BufferedWriter(new FileWriter(nomFich, true))) {
            for (producto prod : lProd) {
                Integer codProd = prod.getCod();
                String descr = prod.getDescr();
                Double prUnit = prod.getPrUnit();

                bw.write((codProd != null) ? codProd.toString() : "");
                bw.write(separador);
                bw.write((descr != null) ? descr : "");
                bw.write(separador);
                bw.write((prUnit != null) ? prUnit.toString() : "");
                bw.newLine();
            }
        } catch (IOException ex) {
            System.out.printf("ERROR: %s%n", ex);
        } finally {
            System.out.println("El proceso ha finalizado.");
        }
    }
}
