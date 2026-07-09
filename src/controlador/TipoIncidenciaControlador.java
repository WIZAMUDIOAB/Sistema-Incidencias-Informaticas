package controlador;

import dao.TipoIncidenciaDAOImpl;
import modelo.TipoIncidencia;
import vista.FrmTipoIncidencia;
import procesos.Mensajes;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TipoIncidenciaControlador implements ActionListener {

    private TipoIncidenciaDAOImpl dao;
    private FrmTipoIncidencia vista;

    public TipoIncidenciaControlador(FrmTipoIncidencia vista) {
        this.vista = vista;
        this.dao = new TipoIncidenciaDAOImpl();

        // Ponemos a la escucha los botones exactos de tu diseño
        this.vista.btnGuardar.addActionListener(this);
        this.vista.btnModificar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnNuevo.addActionListener(this);

        // Cargamos la tabla automáticamente al abrir la ventana
        listarTipos();
    }

    private void listarTipos() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre del tipo");
        modelo.addColumn("Descripción");

        // Llenamos la tabla con los datos de la BD usando getNombreTipo()
        for (TipoIncidencia t : dao.listar()) {
            modelo.addRow(new Object[]{
                t.getIdTipo(), 
                t.getNombreTipo(), 
                t.getDescripcion()
            });
        }

        // Asignamos el modelo usando tu nombre exacto: tblTabla
        vista.tblTabla.setModel(modelo);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // --- BOTÓN GUARDAR ---
        if (e.getSource() == vista.btnGuardar) {
            if (vista.txtNombre.getText().trim().isEmpty()) {
                Mensajes.AlertaError("Ingrese un nombre para la incidencia.");
                return;
            }

            TipoIncidencia tipo = new TipoIncidencia();
            tipo.setNombreTipo(vista.txtNombre.getText().trim()); // Corregido a setNombreTipo
            tipo.setDescripcion(vista.txtDescripcion.getText().trim());

            if (dao.insertar(tipo)) { // Corregido a insertar
                Mensajes.AlertaExito("Tipo de incidencia guardado correctamente.");
                listarTipos(); // Refresca la tabla al instante
                limpiarCampos();
            } else {
                Mensajes.AlertaError("No se pudo guardar la incidencia.");
            }
        }

        // --- BOTÓN MODIFICAR ---
        if (e.getSource() == vista.btnModificar) {
            int fila = vista.tblTabla.getSelectedRow();

            if (fila == -1) {
                Mensajes.AlertaError("Seleccione un registro de la tabla.");
                return;
            }

            TipoIncidencia tipo = new TipoIncidencia();
            tipo.setIdTipo(Integer.parseInt(vista.tblTabla.getValueAt(fila, 0).toString()));
            tipo.setNombreTipo(vista.txtNombre.getText().trim()); // Corregido a setNombreTipo
            tipo.setDescripcion(vista.txtDescripcion.getText().trim());

            if (dao.modificar(tipo)) { // Corregido a modificar
                Mensajes.AlertaExito("Tipo de incidencia actualizado.");
                listarTipos(); // Refresca la tabla al instante
                limpiarCampos();
            } else {
                Mensajes.AlertaError("No se pudo actualizar.");
            }
        }

        // --- BOTÓN ELIMINAR ---
        if (e.getSource() == vista.btnEliminar) {
            int fila = vista.tblTabla.getSelectedRow();

            if (fila == -1) {
                Mensajes.AlertaError("Seleccione un registro de la tabla para eliminar.");
                return;
            }

            int id = Integer.parseInt(vista.tblTabla.getValueAt(fila, 0).toString());

            if (dao.eliminar(id)) { // Usando el método eliminar de tu DAO
                Mensajes.AlertaExito("Tipo de incidencia eliminado.");
                listarTipos(); // Refresca la tabla
                limpiarCampos();
            } else {
                Mensajes.AlertaError("No se pudo eliminar el registro.");
            }
        }

        // --- BOTÓN NUEVO ---
        if (e.getSource() == vista.btnNuevo) {
            limpiarCampos();
        }
    }

    private void limpiarCampos() {
        vista.txtNombre.setText("");
        vista.txtDescripcion.setText("");
        vista.txtNombre.requestFocus();
        try {
            vista.tblTabla.clearSelection();
        } catch(Exception ex) {}
    }
}