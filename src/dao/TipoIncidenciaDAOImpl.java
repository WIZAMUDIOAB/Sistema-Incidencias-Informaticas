package dao;
import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.TipoIncidencia;

public class TipoIncidenciaDAOImpl implements TipoIncidenciaDAO  {
     private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;

    @Override
    public boolean insertar(TipoIncidencia tipo) {
        String sql = "INSERT INTO tipos_incidencia (nombre_tipo, descripcion, estado) VALUES (?, ?, 'A')";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, tipo.getNombreTipo());
            ps.setString(2, tipo.getDescripcion());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al insertar tipo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean modificar(TipoIncidencia tipo) {
        String sql = "UPDATE tipos_incidencia SET nombre_tipo = ?, descripcion = ? WHERE id_tipo = ?";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, tipo.getNombreTipo());
            ps.setString(2, tipo.getDescripcion());
            ps.setInt(3, tipo.getIdTipo());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al modificar tipo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        // Eliminación lógica cambiando el estado a 'I' (Inactivo)
        String sql = "UPDATE tipos_incidencia SET estado = 'I' WHERE id_tipo = ?";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al eliminar tipo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<TipoIncidencia> listar() {
        List<TipoIncidencia> lista = new ArrayList<>();
        String sql = "SELECT * FROM tipos_incidencia WHERE estado = 'A'";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                TipoIncidencia tipo = new TipoIncidencia();
                tipo.setIdTipo(rs.getInt("id_tipo"));
                tipo.setNombreTipo(rs.getString("nombre_tipo"));
                tipo.setDescripcion(rs.getString("descripcion"));
                tipo.setEstado(rs.getString("estado"));
                lista.add(tipo);
            }
        } catch (Exception e) {
            System.out.println("Error al listar tipos: " + e.getMessage());
        }
        return lista;
    }
}
