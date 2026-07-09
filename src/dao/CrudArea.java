package dao;

import java.util.List;
import modelo.Area;

public interface CrudArea {
    public boolean registrar(Area area);
    public boolean actualizar(Area area);
    public boolean eliminar(int id);
    public List<Area> listar();
}