import java.sql.*;

public class JDBC_Scroll {
    public static void main(String[] args) {
        String basedatos = "libro_ad";
        String host = "localhost";
        String port = "3306";
        String parpag = "";
        String urlConnection = "jdbc:mysql://" + host + ":" + port + "/" + basedatos + parpag;
        String user = "libro_ad";
        String pwd = "libro_ad";

        try (Connection c = DriverManager.getConnection(urlConnection, user, pwd);
             Statement s = c.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
             ResultSet rs = s.executeQuery("SELECT * FROM CLIENTES")) {

            // 1. Mostrar todos los clientes del primero al último, indicando el número de fila con getRow()
            System.out.println("=== 1. DEL PRIMERO AL ÚLTIMO ===");
            while (rs.next()) {
                mostrarFila(rs);
            }

            // 2. Mostrar todos los clientes del último al primero, indicando el número de fila con afterLast() y previous()
            System.out.println("\n=== 2. DEL ÚLTIMO AL PRIMERO ===");
            rs.afterLast();
            while (rs.previous()) {
                mostrarFila(rs);
            }

            // 3. Mostrar directamente el segundo cliente con absolute(2)
            System.out.println("\n=== 3. SEGUNDO CLIENTE (absolute(2)) ===");
            if (rs.absolute(2)) {
                mostrarFila(rs);
            } else {
                System.out.println("No existe un segundo cliente.");
            }

            // 4. Mostrar solamente el primer y el último cliente con first() y last() comprobando isFirst() e isLast()
            System.out.println("\n=== 4. PRIMER Y ÚLTIMO CLIENTE ===");
            if (rs.first() && rs.isFirst()) {
                System.out.println("-> Primer cliente (isFirst() = " + rs.isFirst() + "):");
                mostrarFila(rs);
            }
            if (rs.last() && rs.isLast()) {
                System.out.println("-> Último cliente (isLast() = " + rs.isLast() + "):");
                mostrarFila(rs);
            }

            // 5. Mostrar cuántas filas tiene el ResultSet
            System.out.println("\n=== 5. TOTAL DE FILAS ===");
            if (rs.last()) {
                System.out.println("Total de filas en el ResultSet: " + rs.getRow());
            } else {
                System.out.println("El ResultSet está vacío (0 filas).");
            }

        } catch (SQLException e) {
            System.err.println("Error SQL: " + e.getMessage());
            System.err.println("Estado SQL: " + e.getSQLState());
            System.err.println("Código de error: " + e.getErrorCode());
        } catch (Exception e) {
            e.printStackTrace(System.err);
        }
    }

    private static void mostrarFila(ResultSet rs) throws SQLException {
        System.out.println("Fila " + rs.getRow() + "DNI: "
                + rs.getString("DNI") + " Apellidos: "
                + rs.getString("APELLIDOS")
                + " Codigo Postal: "
                + rs.getString("CP"));
        System.out.println("---------------------------");
    }
}


/*
1. Mostrar todos los clientes del primero al ultimo, indicando el numero del fila con getRow()
2. Mostrar todos los clientes del ultimo al primero, indicando el numero del fila con afterLast() y previous()
3. Mostrar directamente el segundo cliente con absolute(2)
4. Mostrar solamente el primer y el ultimo cliente con first() y last() con los metodos isFirst isLast devuelve true
5. Mostrar cuentas filas tiene el ResultSet
 */