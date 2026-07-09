package controlador;

import dao.CrudEmpleadoImp;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
import modelo.Empleado;
import procesos.Mensajes;
import vista.frmEmpleados;

public class ControlEmpleado implements ActionListener {

    private frmEmpleados vista;
    private CrudEmpleadoImp dao;

    public ControlEmpleado(frmEmpleados vista) {

        this.vista = vista;
        dao = new CrudEmpleadoImp();

        vista.btnRegistrar.addActionListener(this);
        vista.btnActualizar.addActionListener(this);
        vista.btnEliminar.addActionListener(this);
        vista.btnNuevo.addActionListener(this);

        listarEmpleados();
    }

    private void listarEmpleados() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("DNI");
        modelo.addColumn("NOMBRES");
        modelo.addColumn("APELLIDOS");
        modelo.addColumn("ID ÁREA");

        for (Empleado emp : dao.listar()) {

            modelo.addRow(new Object[]{
                emp.getIdEmpleado(),
                emp.getDni(),
                emp.getNombres(),
                emp.getApellidos(),
                emp.getIdArea()
            });

        }

        vista.tblDatos.setModel(modelo);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // REGISTRAR
        if (e.getSource() == vista.btnRegistrar) {

            Empleado emp = new Empleado();

            emp.setDni(vista.txtDni.getText().trim());
            emp.setNombres(vista.txtNombres.getText().trim());
            emp.setApellidos(vista.txtApellidos.getText().trim());
            emp.setIdArea(Integer.parseInt(vista.txtIdArea.getText().trim()));

            if (dao.registrar(emp)) {

                Mensajes.AlertaExito("Empleado registrado correctamente.");

                listarEmpleados();

                vista.txtDni.setText("");
                vista.txtNombres.setText("");
                vista.txtApellidos.setText("");
                vista.txtIdArea.setText("");

            } else {

                Mensajes.AlertaError("No se pudo registrar el empleado.");

            }

        }

        // ACTUALIZAR
        if (e.getSource() == vista.btnActualizar) {

            int fila = vista.tblDatos.getSelectedRow();

            if (fila == -1) {

                Mensajes.AlertaError("Seleccione un registro.");
                return;

            }

            Empleado emp = new Empleado();

            emp.setIdEmpleado(Integer.parseInt(vista.tblDatos.getValueAt(fila, 0).toString()));
            emp.setDni(vista.txtDni.getText().trim());
            emp.setNombres(vista.txtNombres.getText().trim());
            emp.setApellidos(vista.txtApellidos.getText().trim());
            emp.setIdArea(Integer.parseInt(vista.txtIdArea.getText().trim()));

            if (dao.actualizar(emp)) {

                Mensajes.AlertaExito("Empleado actualizado correctamente.");

                listarEmpleados();

                vista.txtDni.setText("");
                vista.txtNombres.setText("");
                vista.txtApellidos.setText("");
                vista.txtIdArea.setText("");

                vista.tblDatos.clearSelection();

            } else {

                Mensajes.AlertaError("No se pudo actualizar el empleado.");

            }

        }

        // NUEVO
        if (e.getSource() == vista.btnNuevo) {

            vista.txtDni.setText("");
            vista.txtNombres.setText("");
            vista.txtApellidos.setText("");
            vista.txtIdArea.setText("");

            vista.tblDatos.clearSelection();

        }

        // ELIMINAR
        if (e.getSource() == vista.btnEliminar) {

            Mensajes.AlertaError("El método eliminar aún no ha sido implementado.");

        }

    }

}