package dao;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Area;

public class CrudAreaImp implements CrudArea {

    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;

    @Override
    public boolean registrar(Area area) {
        // Corregido: Usamos 'nombre' que es como está en tu script SQL
        String sql = "INSERT INTO areas (nombre, activo) VALUES (?, 1)";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, area.getNombreArea());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al registrar área: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Area area) {
        // Corregido: Usamos 'nombre' para la actualización
        String sql = "UPDATE areas SET nombre = ? WHERE id_area = ?";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, area.getNombreArea());
            ps.setInt(2, area.getIdArea());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al actualizar área: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "UPDATE areas SET activo = 0 WHERE id_area = ?";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al eliminar área: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Area> listar() {
        List<Area> lista = new ArrayList<>();
        String sql = "SELECT * FROM areas WHERE activo = 1";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Area area = new Area();
                area.setIdArea(rs.getInt("id_area"));
                // Corregido: Extraemos la columna 'nombre' de la fila de la BD
                area.setNombreArea(rs.getString("nombre"));
                lista.add(area);
            }
        } catch (Exception e) {
            System.out.println("Error al listar áreas: " + e.getMessage());
        }
        return lista;
    }
}