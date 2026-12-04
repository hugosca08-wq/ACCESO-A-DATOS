import java.sql.*;

public class JDBC_Sentencia_Preparada4 {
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
                PreparedStatement sInsert = c.prepareStatement( "insert into libros (isbn, titulo, autor, paginas) values (?,?,?,?)")) {
            Object[][] datosLibros = {
                    {"97884737604947" , "Rayuela" , "Cortázar", 600},
                    {"9788420674209" , "La sombra del viento" , "Ruiz Zafón" , 576},
                    {"9788491050001" , "Libro sin ficha técnica", "Anonimo", null}
            };
            for (Object[] datosLibro: datosLibros) {
                sInsert.setString(1,  datosLibro[0].toString());
                sInsert.setString(2,  datosLibro[1].toString());
                sInsert.setString(3,  datosLibro[2].toString());

                if (datosLibro[3] != null) {
                sInsert.setInt(4, (Integer) datosLibro[3]);
                }else {
                    sInsert.setNull(4, Types.INTEGER);
                }
                sInsert.executeUpdate();
                
            }




        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

}
}
