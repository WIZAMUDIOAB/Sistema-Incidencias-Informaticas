package dao;

import java.util.List;
import modelo.Area;

public interface CrudArea {
    boolean registrar(Area area);
    boolean actualizar(Area area);
    List<Area> listar ();

}