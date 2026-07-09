package dao;

import java.util.List;
import modelo.Empleado;

public interface CrudEmpleado {

    boolean registrar(Empleado empleado);

    boolean actualizar(Empleado empleado);

    List<Empleado> listar();

}
