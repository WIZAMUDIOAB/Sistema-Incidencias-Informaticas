package dao;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Area;

public class CrudAreaImp implements CrudArea {

    @Override
    public boolean registrar(Area area) {

        Connection cn = Conexion.getConexion();

        String sql = "INSERT INTO areas(nombre_area) VALUES(?)";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, area.getNombreArea());

            ps.executeUpdate();

            ps.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Error Registrar Área: " + e.getMessage());

        }

        return false;
    }

    @Override
    public boolean actualizar(Area area) {

        Connection cn = Conexion.getConexion();

        String sql = "UPDATE areas SET nombre_area=? WHERE id_area=?";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, area.getNombreArea());
            ps.setInt(2, area.getIdArea());

            ps.executeUpdate();

            ps.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Error Actualizar Área: " + e.getMessage());

        }

        return false;
    }

    @Override
    public List<Area> listar() {

        List<Area> lista = new ArrayList<>();

        Connection cn = Conexion.getConexion();

        String sql = "SELECT * FROM areas";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Area area = new Area();

                area.setIdArea(rs.getInt("id_area"));
                area.setNombreArea(rs.getString("nombre_area"));

                lista.add(area);

            }

            rs.close();
            ps.close();

        } catch (SQLException e) {

            System.out.println("Error Listar Área: " + e.getMessage());

        }

        return lista;
    }

}