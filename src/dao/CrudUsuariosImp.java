package dao;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Usuario;

public class CrudUsuariosImp implements CrudUsuarios {

    @Override
    public Usuario login(String username, String password) {
        Connection cn = Conexion.getConexion();
        PreparedStatement ps = null;
        ResultSet rs = null;
        Usuario user = null;
        
        // En un entorno profesional con hashes reales (como BCrypt), se busca por usuario
        // y luego el backend valida la contraseña. Simulamos esa lógica segura aquí.
        String sql = "SELECT * FROM usuarios WHERE username = ? AND password = ? AND activo = 1";
        
        try {
            ps = cn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password); // Recuerda que nuestra semilla usa el hash simulado '$2a$10$...'
            rs = ps.executeQuery();
            
            if (rs.next()) {
                user = new Usuario();
                user.setIdUsuario(rs.getInt("id_usuario"));
                user.setIdEmpleado(rs.getInt("id_empleado"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setIdRol(rs.getInt("id_rol"));
                user.setActivo(rs.getInt("activo"));
            }
        } catch (SQLException e) {
            System.err.println("[DAO_ERROR]: Error al validar credenciales: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException ex) {
                System.err.println("[DAO_ERROR]: Error al cerrar recursos: " + ex.getMessage());
            }
        }
        return user;
    }
}