import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBC_Sentencia_Preparada {
    public static void main(String[] args) {
        String basedatos = "libro_ad";
        String host = "localhost";
        String port = "3306";
        String parpag = "";
        String urlConnection = "jdbc:mySQL://" + host + ":" + port + "/" + basedatos + parpag;
        String user = "libro_ad";
        String pwd = "libro_ad";
        try(
                Connection c = DriverManager.getConnection(urlConnection, user, pwd);
                PreparedStatement sInsert = c.prepareStatement( "insert into clientes (dni, apellidos, cp) values (?,?,?)")) {
                int i = 1;
                sInsert.setString(1, "98765432X");
                sInsert.setString(2, "CORTIJO");
                sInsert.setInt(3, 44126);
                sInsert.executeUpdate();


                sInsert.setString(1, "54321098E");
                sInsert.setString(2, "ARRIBAS");
                sInsert.setNull(3, java.sql.Types.INTEGER);
                sInsert.executeUpdate();

                sInsert.setString(1, "21098765B");
                sInsert.setString(2, "ESCUDERO");
                sInsert.setInt(3, 29730);
                sInsert.executeUpdate();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

}
}
