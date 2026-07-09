package dao;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Empleado;

public class CrudEmpleadoImp implements CrudEmpleado {

    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;

    @Override
    public boolean registrar(Empleado emp) {
        String sql = "INSERT INTO empleados (dni, nombres, apellidos, correo, telefono, id_area, activo) VALUES (?, ?, ?, ?, ?, ?, 1)";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, emp.getDni());
            ps.setString(2, emp.getNombres());
            ps.setString(3, emp.getApellidos());
            ps.setString(4, emp.getCorreo());
            ps.setString(5, emp.getTelefono());
            ps.setInt(6, emp.getIdArea());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al registrar empleado: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Empleado emp) {
        String sql = "UPDATE empleados SET dni = ?, nombres = ?, apellidos = ?, correo = ?, telefono = ?, id_area = ? WHERE id_empleado = ?";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, emp.getDni());
            ps.setString(2, emp.getNombres());
            ps.setString(3, emp.getApellidos());
            ps.setString(4, emp.getCorreo());
            ps.setString(5, emp.getTelefono());
            ps.setInt(6, emp.getIdArea());
            ps.setInt(7, emp.getIdEmpleado());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al actualizar empleado: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "UPDATE empleados SET activo = 0 WHERE id_empleado = ?";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al eliminar empleado: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Empleado> listar() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleados WHERE activo = 1";
        try {
            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Empleado emp = new Empleado();
                emp.setIdEmpleado(rs.getInt("id_empleado"));
                emp.setDni(rs.getString("dni"));
                emp.setNombres(rs.getString("nombres"));
                emp.setApellidos(rs.getString("apellidos"));
                emp.setCorreo(rs.getString("correo"));
                emp.setTelefono(rs.getString("telefono"));
                emp.setIdArea(rs.getInt("id_area"));
                lista.add(emp);
            }
        } catch (Exception e) {
            System.out.println("Error al listar empleados: " + e.getMessage());
        }
        return lista;
    }
}