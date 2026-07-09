package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
public class Conexion {
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver"; 
    private static final String URL = "jdbc:mysql://localhost:3306/db_incidencias_empresariales?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = ""; 
        private static Connection cn = null;
    private Conexion() {}
    public static Connection getConexion() {
        try {
            if (cn == null || cn.isClosed()) {
                try {
                    Class.forName(DRIVER);
                    cn = DriverManager.getConnection(URL, USER, PASSWORD);
                    System.out.println("[DB_INFO]: Conexión establecida con éxito.");
                } catch (ClassNotFoundException e) {
                    JOptionPane.showMessageDialog(null, "Error de Driver: " + e.getMessage());
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "Error: Encienda el MySQL de XAMPP.\n" + e.getMessage());
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error de verificación: " + ex.getMessage());
        }
        return cn;
    }
    public static void cerrarConexion() {
        try {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar: " + e.getMessage());
        }
    }
}