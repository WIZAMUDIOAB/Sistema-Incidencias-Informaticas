package controlador;

import dao.CrudAreaImp;
import modelo.Area;
import vista.frmÁreas; 
import procesos.Mensajes;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControlArea implements ActionListener {

    private CrudAreaImp dao;
    private frmÁreas vista;

    public ControlArea(frmÁreas vista) {
        this.vista = vista;
        this.dao = new CrudAreaImp();

        // Escucha de eventos basados en tus componentes del Navigator
        this.vista.btnRegistrar.addActionListener(this);
        this.vista.btnActualizar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnNuevo.addActionListener(this);

        listarAreas();
    }

    private void listarAreas() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID Área");
        modelo.addColumn("Nombre del Área");

        for (Area area : dao.listar()) {
            modelo.addRow(new Object[]{
                area.getIdArea(),
                area.getNombreArea()
            });
        }
        vista.tblDatosArea.setModel(modelo);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // --- BOTÓN REGISTRAR ---
        if (e.getSource() == vista.btnRegistrar) {
            if (vista.txtNombreArea.getText().trim().isEmpty()) {
                Mensajes.AlertaError("El nombre del área es obligatorio.");
                return;
            }

            Area area = new Area();
            area.setNombreArea(vista.txtNombreArea.getText().trim());

            if (dao.registrar(area)) {
                Mensajes.AlertaExito("Área registrada correctamente.");
                listarAreas();
                limpiarCampos();
            } else {
                Mensajes.AlertaError("No se pudo registrar el área.");
            }
        }

        // --- BOTÓN ACTUALIZAR ---
        if (e.getSource() == vista.btnActualizar) {
            int fila = vista.tblDatosArea.getSelectedRow();
            if (fila == -1) {
                Mensajes.AlertaError("Seleccione una fila de la tabla.");
                return;
            }

            Area area = new Area();
            area.setIdArea(Integer.parseInt(vista.tblDatosArea.getValueAt(fila, 0).toString()));
            area.setNombreArea(vista.txtNombreArea.getText().trim());

            if (dao.actualizar(area)) {
                Mensajes.AlertaExito("Área actualizada correctamente.");
                listarAreas();
                limpiarCampos();
            } else {
                Mensajes.AlertaError("No se pudo actualizar el área.");
            }
        }

        // --- BOTÓN ELIMINAR ---
        if (e.getSource() == vista.btnEliminar) {
            int fila = vista.tblDatosArea.getSelectedRow();
            if (fila == -1) {
                Mensajes.AlertaError("Seleccione el área que desea eliminar.");
                return;
            }

            int id = Integer.parseInt(vista.tblDatosArea.getValueAt(fila, 0).toString());

            if (dao.eliminar(id)) {
                Mensajes.AlertaExito("Área eliminada.");
                listarAreas();
                limpiarCampos();
            } else {
                Mensajes.AlertaError("No se pudo eliminar el área.");
            }
        }

        // --- BOTÓN NUEVO ---
        if (e.getSource() == vista.btnNuevo) {
            limpiarCampos();
        }
    }

    private void limpiarCampos() {
        vista.txtNombreArea.setText("");
        vista.txtNombreArea.requestFocus();
        try {
            vista.tblDatosArea.clearSelection();
        } catch (Exception ex) {}
    }
}