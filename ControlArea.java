
package controlador;

import dao.CrudAreaImp;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
import modelo.Area;
import procesos.Mensajes;
import vista.frmÁreas;

public class ControlArea implements ActionListener {

    private frmÁreas vista;
    private CrudAreaImp dao;

    public ControlArea(frmÁreas vista) {
        this.vista = vista;
        dao = new CrudAreaImp();

        vista.btnRegistrar.addActionListener(this);
        vista.btnActualizar.addActionListener(this);
        vista.btnEliminar.addActionListener(this);
        vista.btnNuevo.addActionListener(this);

        listarAreas();
    }

    private void listarAreas() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Área");

        for (Area a : dao.listar()) {
            modelo.addRow(new Object[]{
                a.getIdArea(),
                a.getNombreArea()
            });
        }

        vista.tblDatosArea.setModel(modelo);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnRegistrar) {

            if (vista.txtNombreArea.getText().trim().isEmpty()) {
                Mensajes.AlertaError("Ingrese un nombre.");
                return;
            }

            Area a = new Area();
            a.setNombreArea(vista.txtNombreArea.getText());

            if (dao.registrar(a)) {
                Mensajes.AlertaExito("Área registrada.");
                listarAreas();
            }

        }

        if (e.getSource() == vista.btnActualizar) {

            int fila = vista.tblDatosArea.getSelectedRow();

            if (fila == -1) {
                Mensajes.AlertaError("Seleccione un registro.");
                return;
            }

            Area a = new Area();

            a.setIdArea(Integer.parseInt(vista.tblDatosArea.getValueAt(fila, 0).toString()));
            a.setNombreArea(vista.txtNombreArea.getText());

            if (dao.actualizar(a)) {
                Mensajes.AlertaExito("Área actualizada.");
                listarAreas();
            }

        }

        if (e.getSource() == vista.btnNuevo) {

            vista.txtNombreArea.setText("");
            vista.tblDatosArea.clearSelection();
        }

    }

}