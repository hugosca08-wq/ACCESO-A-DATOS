import java.sql.*;

public class JDBC_Sentencia_Preparada2 {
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
                Object[][] datosClientes = {
                        {"97531975F" , "TOBOSO" , 43245},
                        {"90817263R" , "GARDE" , null}
                };

                for (Object[] datosCliente: datosClientes) {
                    int i = 0;
                    sInsert.setString(i+1, (String) datosCliente[i++]);
                    //sInsert.setString(i+1, (String) datosCliente[i++], Types.VARCHAR);
                    //sInsert.setString(i+1, (String) datosCliente[i++], Types.INTEGER);
                    sInsert.executeUpdate();
                }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

}
}
