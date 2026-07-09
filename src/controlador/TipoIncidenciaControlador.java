package controlador;
import dao.TipoIncidenciaDAOImpl;
import vista.FrmTipoIncidencia;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TipoIncidenciaControlador implements ActionListener {
      private TipoIncidenciaDAOImpl dao;
    private FrmTipoIncidencia vista;

    public TipoIncidenciaControlador(FrmTipoIncidencia vista) {
        this.vista = vista;
        this.dao = new TipoIncidenciaDAOImpl();

        vista.btnGuardar.addActionListener(this);
        vista.btnModificar.addActionListener(this);
        vista.btnEliminar.addActionListener(this);
        vista.btnNuevo.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnGuardar) {
            System.out.println("Guardar");
        }

        if (e.getSource() == vista.btnModificar) {
            System.out.println("Modificar");
        }

        if (e.getSource() == vista.btnEliminar) {
            System.out.println("Eliminar");
        }

        if (e.getSource() == vista.btnNuevo) {
            vista.txtNombre.setText("");
            vista.txtDescripcion.setText("");
            vista.txtNombre.requestFocus();
        }
    }
}
