package vallegrade.edu.pe.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // URL corregida con parámetros de estabilidad para RDS
    private static final String URL = "jdbc:mysql://paleesdb.chrtzh6gakul.us-east-1.rds.amazonaws.com/tienda?connectTimeout=20000&socketTimeout=20000&autoReconnect=true";
    private static final String USER =  "admin";
    private static final String PASS = "ConcaFlores312007";

    public static Connection getConexion() {
        Connection con = null;
        try {
            // Cargar el driver JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establecer la conexión con los nuevos timeouts
            con = DriverManager.getConnection(URL, USER, PASS);

            // Asegurar que las transacciones se manejen fuera de esta capa si es necesario.
            // con.setAutoCommit(true); está bien si no usas transacciones complejas.

            System.out.println("✅ Conexión exitosa a: " + URL);

        } catch (Exception e) {
            // En caso de fallo de red o credenciales
            System.err.println("❌ Error de conexión: " + e.getMessage());
            e.printStackTrace();
        }
        return con;
    }
}