package dao;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Empleado;

public class CrudEmpleadoImp implements CrudEmpleado {

    @Override
    public boolean registrar(Empleado emp) {

        Connection cn = Conexion.getConexion();

        String sql = "INSERT INTO empleados(dni,nombres,apellidos,id_area) VALUES(?,?,?,?)";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, emp.getDni());
            ps.setString(2, emp.getNombres());
            ps.setString(3, emp.getApellidos());
            ps.setInt(4, emp.getIdArea());

            ps.executeUpdate();
            ps.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Error Registrar Empleado: " + e.getMessage());

        }

        return false;
    }

    @Override
    public boolean actualizar(Empleado emp) {

        Connection cn = Conexion.getConexion();

        String sql = "UPDATE empleados SET dni=?, nombres=?, apellidos=?, id_area=? WHERE id_empleado=?";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, emp.getDni());
            ps.setString(2, emp.getNombres());
            ps.setString(3, emp.getApellidos());
            ps.setInt(4, emp.getIdArea());
            ps.setInt(5, emp.getIdEmpleado());

            ps.executeUpdate();
            ps.close();

            return true;

        } catch (SQLException e) {

            System.out.println("Error Actualizar Empleado: " + e.getMessage());

        }

        return false;
    }

    @Override
    public List<Empleado> listar() {

        List<Empleado> lista = new ArrayList<>();

        Connection cn = Conexion.getConexion();

        String sql = "SELECT * FROM empleados";

        try {

            PreparedStatement ps = cn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Empleado emp = new Empleado();

                emp.setIdEmpleado(rs.getInt("id_empleado"));
                emp.setDni(rs.getString("dni"));
                emp.setNombres(rs.getString("nombres"));
                emp.setApellidos(rs.getString("apellidos"));
                emp.setIdArea(rs.getInt("id_area"));

                lista.add(emp);

            }

            rs.close();
            ps.close();

        } catch (SQLException e) {

            System.out.println("Error Listar Empleados: " + e.getMessage());

        }

        return lista;
    }

}
