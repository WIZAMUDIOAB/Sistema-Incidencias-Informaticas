package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyVetoException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.Timer;
import vista.FrmMenuPrincipal;

public class ControladorMenuPrincipal implements ActionListener {

    private final FrmMenuPrincipal vista;
    private final String nombreUsuario; // String temporal para pruebas. Luego tu equipo lo cambiará al objeto de Base de Datos.

    public ControladorMenuPrincipal(FrmMenuPrincipal vista, String nombreUsuario) {
        this.vista = vista;
        this.nombreUsuario = nombreUsuario;
        
        // 1. Inicializar la configuración visual
        inicializarVista();
        
        // 2. Poner a la escucha los botones de tu FrmMenuPrincipal
        this.vista.menuIncidencias.addActionListener(this);
        this.vista.menuEmpleados.addActionListener(this);
        this.vista.menuAreas.addActionListener(this);
    }

    private void inicializarVista() {
        vista.setTitle("Sistema de Incidencias Informáticas - Menú Principal");
        vista.setExtendedState(JFrame.MAXIMIZED_BOTH); // Fuerza a que la ventana inicie en pantalla completa
        
        // Reflejar el nombre en la barra de estado
        vista.lblUsuarioLogueado.setText("Usuario activo: " + nombreUsuario);
        
        iniciarReloj();
    }

    private void iniciarReloj() {
        // Hilo en segundo plano que actualiza la hora cada segundo (1000 milisegundos)
        Timer timer = new Timer(1000, (ActionEvent e) -> {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            vista.lblFechaHora.setText("Fecha y Hora: " + sdf.format(new Date()));
        });
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Aquí está la ruta de conexión con los requerimientos de tus compañeros
        if (e.getSource() == vista.menuIncidencias) {
            // Cuando tu compañero termine, descomentarás esto:
            // vista.FrmIncidencias frm = new vista.FrmIncidencias();
            // abrirInternalFrame(frm);
            System.out.println("Clic detectado: Abrir Mantenimiento de Incidencias");
        } 
        else if (e.getSource() == vista.menuEmpleados) {
            System.out.println("Clic detectado: Abrir Mantenimiento de Empleados");
        }
        else if (e.getSource() == vista.menuAreas) {
            System.out.println("Clic detectado: Abrir Mantenimiento de Áreas");
        }
    }

    /**
     * LÓGICA MDI AVANZADA: 
     * Evita que el usuario abra 20 veces la misma ventana y colapse el sistema.
     */
    private void abrirInternalFrame(JInternalFrame jif) {
        JInternalFrame[] ventanasAbiertas = vista.desktopPane.getAllFrames();
        
        for (JInternalFrame ventana : ventanasAbiertas) {
            if (ventana.getClass().equals(jif.getClass())) {
                try {
                    ventana.setSelected(true); // Si ya está abierta, la trae al frente
                    return;
                } catch (PropertyVetoException ex) {
                    System.err.println("Error al enfocar la ventana: " + ex.getMessage());
                }
            }
        }
        
        vista.desktopPane.add(jif);
        
        // Lógica matemática para centrar el InternalFrame en tu pantalla
        int x = (vista.desktopPane.getWidth() / 2) - jif.getWidth() / 2;
        int y = (vista.desktopPane.getHeight() / 2) - jif.getHeight() / 2;
        jif.setLocation(x, y);
        jif.setVisible(true);
    }
}