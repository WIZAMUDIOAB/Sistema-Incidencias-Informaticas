package controlador;

import dao.CrudEmpleadoImp;
import modelo.Empleado;
// Asegúrate de que el nombre de tu vista sea este, o cámbialo si es diferente
import vista.frmEmpleados; 
import procesos.Mensajes;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControlEmpleado implements ActionListener {

    private CrudEmpleadoImp dao;
    private frmEmpleados vista;

    public ControlEmpleado(frmEmpleados vista) {
        this.vista = vista;
        this.dao = new CrudEmpleadoImp();

        // Ponemos a la escucha los botones usando tus nombres exactos
        this.vista.btnRegistrar.addActionListener(this);
        this.vista.btnActualizar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnNuevo.addActionListener(this);

        listarEmpleados();
    }

    private void listarEmpleados() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("DNI");
        modelo.addColumn("Nombres");
        modelo.addColumn("Apellidos");
        modelo.addColumn("Correo");
        modelo.addColumn("Teléfono");
        modelo.addColumn("ID Área");

        for (Empleado emp : dao.listar()) {
            modelo.addRow(new Object[]{
                emp.getIdEmpleado(),
                emp.getDni(),
                emp.getNombres(),
                emp.getApellidos(),
                emp.getCorreo(),
                emp.getTelefono(),
                emp.getIdArea()
            });
        }
        // Asumo que tu tabla se llama tblTabla, si se llama diferente (ej. jTable1), cámbialo aquí
        vista.tblDatos.setModel(modelo);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // --- BOTÓN REGISTRAR ---
        if (e.getSource() == vista.btnRegistrar) {
            if (vista.txtDni1.getText().trim().isEmpty() || vista.txtCorreo.getText().trim().isEmpty()) {
                Mensajes.AlertaError("DNI y Correo son obligatorios.");
                return;
            }

            Empleado emp = new Empleado();
            emp.setDni(vista.txtDni1.getText().trim());
            emp.setNombres(vista.txtNombres1.getText().trim());
            emp.setApellidos(vista.txtApellidos.getText().trim());
            emp.setCorreo(vista.txtCorreo.getText().trim());
            emp.setTelefono(vista.txtTelefono.getText().trim());
            emp.setIdArea(Integer.parseInt(vista.txtIdArea.getText().trim()));

            if (dao.registrar(emp)) {
                Mensajes.AlertaExito("Empleado registrado correctamente.");
                listarEmpleados();
                limpiarCampos();
            } else {
                Mensajes.AlertaError("No se pudo registrar el empleado.");
            }
        }

        // --- BOTÓN ACTUALIZAR ---
        if (e.getSource() == vista.btnActualizar) {
            int fila = vista.tblDatos.getSelectedRow();
            if (fila == -1) {
                Mensajes.AlertaError("Seleccione un registro de la tabla.");
                return;
            }

            Empleado emp = new Empleado();
            emp.setIdEmpleado(Integer.parseInt(vista.tblDatos.getValueAt(fila, 0).toString()));
            emp.setDni(vista.txtDni1.getText().trim());
            emp.setNombres(vista.txtNombres1.getText().trim());
            emp.setApellidos(vista.txtApellidos.getText().trim());
            emp.setCorreo(vista.txtCorreo.getText().trim());
            emp.setTelefono(vista.txtTelefono.getText().trim());
            emp.setIdArea(Integer.parseInt(vista.txtIdArea.getText().trim()));

            if (dao.actualizar(emp)) {
                Mensajes.AlertaExito("Empleado actualizado.");
                listarEmpleados();
                limpiarCampos();
            } else {
                Mensajes.AlertaError("No se pudo actualizar.");
            }
        }

        // --- BOTÓN ELIMINAR ---
        if (e.getSource() == vista.btnEliminar) {
            int fila = vista.tblDatos.getSelectedRow();
            if (fila == -1) {
                Mensajes.AlertaError("Seleccione un empleado para eliminar.");
                return;
            }

            int id = Integer.parseInt(vista.tblDatos.getValueAt(fila, 0).toString());

            if (dao.eliminar(id)) {
                Mensajes.AlertaExito("Empleado eliminado.");
                listarEmpleados();
                limpiarCampos();
            } else {
                Mensajes.AlertaError("No se pudo eliminar.");
            }
        }

        // --- BOTÓN NUEVO ---
        if (e.getSource() == vista.btnNuevo) {
            limpiarCampos();
        }
    }

    private void limpiarCampos() {
        vista.txtDni1.setText("");
        vista.txtNombres1.setText("");
        vista.txtApellidos.setText("");
        vista.txtCorreo.setText("");
        vista.txtTelefono.setText("");
        vista.txtIdArea.setText("");
        vista.txtDni1.requestFocus();
        try {
            vista.tblDatos.clearSelection();
        } catch(Exception ex) {}
    }
}