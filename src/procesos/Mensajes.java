package procesos;

import javax.swing.JOptionPane;

public class Mensajes {
    public static void AlertaExito(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Éxito del Sistema", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void AlertaError(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Error del Sistema", JOptionPane.ERROR_MESSAGE);
    }
}