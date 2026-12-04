import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;

public class JDBC_CrearProcedimiento {

    public static void main(String[] args) {

        // Datos de conexión

        // Sin DELIMITER: el bloque completo va como una sola cadena
        String sqlDrop = "DROP PROCEDURE IF EXISTS listado_parcial_clientes";

        String sqlCreate = """
                CREATE PROCEDURE listado_parcial_clientes (IN in_dni CHAR(9),
                    INOUT inout_long INT)
                BEGIN
                    DECLARE apell VARCHAR(32) DEFAULT NULL;
                    SELECT apellidos FROM clientes WHERE DNI=in_dni INTO apell;
                    SET inout_long = inout_long + LENGTH(apell);
                    SELECT dni, apellidos FROM clientes WHERE apellidos<=apell
                    ORDER BY apellidos;
                END
                """;

        // try (Connection c = DriverManager.getConnection(urlConnection, user, pwd)) {

    }
}