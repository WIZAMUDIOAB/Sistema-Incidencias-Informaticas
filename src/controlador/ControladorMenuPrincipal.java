package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyVetoException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.Timer;

// Imports de las ventanas visuales
import vista.FrmMenuPrincipal;
import vista.FrmTipoIncidencia;
import vista.frmEmpleados;
import vista.frmÁreas;

public class ControladorMenuPrincipal implements ActionListener {

    private final FrmMenuPrincipal vista;
    private final String nombreUsuario; 

    public ControladorMenuPrincipal(FrmMenuPrincipal vista, String nombreUsuario) {
        this.vista = vista;
        this.nombreUsuario = nombreUsuario;
        
        inicializarVista();
        
        this.vista.menuIncidencias.addActionListener(this);
        this.vista.menuEmpleados.addActionListener(this);
        this.vista.menuAreas.addActionListener(this);
    }

    private void inicializarVista() {
        vista.setTitle("Sistema de Incidencias Informáticas - Menú Principal");
        vista.setExtendedState(JFrame.MAXIMIZED_BOTH); 
        
        vista.lblUsuarioLogueado.setText("Usuario activo: " + nombreUsuario);
        
        iniciarReloj();
    }

    private void iniciarReloj() {
        Timer timer = new Timer(1000, (ActionEvent e) -> {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            vista.lblFechaHora.setText("Fecha y Hora: " + sdf.format(new Date()));
        });
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == vista.menuIncidencias) {
            FrmTipoIncidencia frm = new FrmTipoIncidencia();
            // ¡AQUÍ ESTÁ LA SOLUCIÓN! Conectamos la ventana con su controlador
            TipoIncidenciaControlador control = new TipoIncidenciaControlador(frm);
            abrirInternalFrame(frm);
        } 
        else if (e.getSource() == vista.menuEmpleados) {
            frmEmpleados frm = new frmEmpleados();
            // Inyectamos el cerebro a la ventana Empleados
            ControlEmpleado control = new ControlEmpleado(frm);
            abrirInternalFrame(frm);
        }
        else if (e.getSource() == vista.menuAreas) {
            frmÁreas frm = new frmÁreas();
            // Inyectamos el cerebro a la ventana Áreas
            ControlArea control = new ControlArea(frm);
            abrirInternalFrame(frm);
        }
    }

    private void abrirInternalFrame(JInternalFrame jif) {
        JInternalFrame[] ventanasAbiertas = vista.desktopPane.getAllFrames();
        
        for (JInternalFrame ventana : ventanasAbiertas) {
            if (ventana.getClass().equals(jif.getClass())) {
                try {
                    ventana.setSelected(true); 
                    return;
                } catch (PropertyVetoException ex) {
                    System.err.println("Error al enfocar la ventana: " + ex.getMessage());
                }
            }
        }
        
        vista.desktopPane.add(jif);
        
        int x = (vista.desktopPane.getWidth() / 2) - jif.getWidth() / 2;
        int y = (vista.desktopPane.getHeight() / 2) - jif.getHeight() / 2;
        jif.setLocation(x, y);
        jif.setVisible(true);
    }
}