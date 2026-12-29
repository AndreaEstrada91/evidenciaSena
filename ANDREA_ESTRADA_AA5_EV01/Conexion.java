import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * CONFIGURACIÓN DE CONEXIÓN
 * Clase auxiliar para conectar el Servicio Web con la base de datos MySQL.
 */
public class Conexion {
    // Parámetros de conexión a la base de datos local
    private static final String URL = "jdbc:mysql://localhost:3306/artechsanias_db";
    private static final String USER = "root"; 
    private static final String PASSWORD = ""; // Coloca aquí la contraseña de tu MySQL Workbench si tienes una

    /**
     * Método estático para obtener la conexión activa.
     * @return Connection objeto de conexión listo para usar.
     * @throws SQLException Si ocurre un error al conectar.
     */
    public static Connection conectar() throws SQLException {
        try {
            // Asegura que el driver de MySQL esté cargado en memoria
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver de MySQL no encontrado: " + e.getMessage());
        }
    }
}