package dao;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.TipoIncidencia;

public class TipoIncidenciaDAOImpl implements TipoIncidenciaDAO {

    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;

    @Override
    public boolean insertar(TipoIncidencia tipo) {
        // Corregido: tipo_incidencia y columna 'activo' en lugar de estado
        String sql = "INSERT INTO tipo_incidencia (nombre, descripcion, activo) VALUES (?, ?, 1)";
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
        // Corregido: tipo_incidencia
        String sql = "UPDATE tipo_incidencia SET nombre = ?, descripcion = ? WHERE id_tipo = ?";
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
        // Corregido: tipo_incidencia y eliminación lógica cambiando 'activo' a 0
        String sql = "UPDATE tipo_incidencia SET activo = 0 WHERE id_tipo = ?";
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
        // Corregido: tipo_incidencia y estado activo = 1
        String sql = "SELECT * FROM tipo_incidencia WHERE activo = 1";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                TipoIncidencia tipo = new TipoIncidencia();
                tipo.setIdTipo(rs.getInt("id_tipo"));
                tipo.setNombreTipo(rs.getString("nombre")); // Según tu script la columna se llama 'nombre'
                tipo.setDescripcion(rs.getString("descripcion"));
                tipo.setEstado(String.valueOf(rs.getInt("activo"))); // Convierte el tinyint a string para tu modelo
                lista.add(tipo);
            }
        } catch (Exception e) {
            System.out.println("Error al listar tipos: " + e.getMessage());
        }
        return lista;
    }
}