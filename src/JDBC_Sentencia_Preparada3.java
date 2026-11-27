import java.sql.*;

public class JDBC_Sentencia_Preparada3 {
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
                Statement s = c.createStatement();) {
            s.execute("CREATE TABLE IF NOT EXISTS libros(" +
                    "isbn VARCHAR(13) PRIMARY KEY," +
                    "titulo VARCHAR(100) NOT NULL, " +
                    "autor VARCHAR(60) NOT NULL, " +
                    "paginas INT" +
                    ");"

            );


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

}
}
