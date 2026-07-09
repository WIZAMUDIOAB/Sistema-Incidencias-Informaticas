
package dao;
import java.util.List;
import modelo.TipoIncidencia;
public interface TipoIncidenciaDAO {
       public boolean insertar(TipoIncidencia tipo);
    public boolean modificar(TipoIncidencia tipo);
    public boolean eliminar(int id);
    public List<TipoIncidencia> listar();
}
