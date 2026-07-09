package controlador;

import dao.CrudUsuariosImp;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Usuario;
import procesos.Mensajes;
import vista.Login;
import vista.FrmMenuPrincipal; // Importamos la vista del menú

public class ControlLogin implements ActionListener {
    
    private Login vistaLogin;
    private CrudUsuariosImp daoUsuarios;

    public ControlLogin(Login vistaLogin) {
        this.vistaLogin = vistaLogin;
        this.daoUsuarios = new CrudUsuariosImp();
        
        // Escuchar los clics de la ventana de forma explícita
        this.vistaLogin.btnIngresar.addActionListener(this);
        this.vistaLogin.btnSalir.addActionListener(this);
    }
    
    public void inicializarVista() {
        vistaLogin.setTitle("Acceso Corporativo - Gestión de Incidencias");
        vistaLogin.setLocationRelativeTo(null); // Centrar pantalla
        vistaLogin.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vistaLogin.btnSalir) {
            System.exit(0);
        }
        
        if (e.getSource() == vistaLogin.btnIngresar) {
            String txtUser = "";
            String txtPass = "";
            
            // Método de lectura tolerante a fallos de componentes (JTextField o JPasswordField)
            try {
                txtUser = vistaLogin.txtUsuario.getText().trim();
                
                // Intentamos leerlo usando getText() que funciona universalmente si Swing se desfasó
                txtPass = vistaLogin.txtPassword.getText().trim(); 
            } catch (Exception ex) {
                // Si el IDE exige estrictamente el método de Password por ser JPasswordField puro en JDK 25
                try {
                    char[] passwordChars = vistaLogin.txtPassword.getPassword();
                    txtPass = new String(passwordChars).trim();
                } catch (Exception ex2) {
                    System.err.println("Error crítico al leer los componentes gráficos: " + ex2.getMessage());
                }
            }
            
            // Validación de campos vacíos
            if (txtUser.isEmpty() || txtPass.isEmpty()) {
                Mensajes.AlertaError("Por favor, complete todos los campos obligatorios.");
                return;
            }
            
            // Evaluación contra la base de datos mediante el DAO
            Usuario validado = daoUsuarios.login(txtUser, txtPass);
            
            if (validado != null) {
                Mensajes.AlertaExito("¡Bienvenido al Sistema, " + validado.getUsername() + "!");
                vistaLogin.dispose(); // Cierra la ventana del login
                
                System.out.println("[SISTEMA]: Login Exitoso. Redirigiendo a Menú Principal...");
                
                // --- AQUÍ ESTÁ LA CONEXIÓN EXACTA AL MENÚ ---
                // 1. Creamos la ventana del menú
                FrmMenuPrincipal menu = new FrmMenuPrincipal();
                
                // 2. Le conectamos su controlador pasándole el nombre del usuario real de la BD
                ControladorMenuPrincipal controlMenu = new ControladorMenuPrincipal(menu, validado.getUsername());
                
                // 3. Mostramos el menú
                menu.setVisible(true);
                // ---------------------------------------------
                
            } else {
                Mensajes.AlertaError("Credenciales incorrectas o usuario inactivo.");
            }
        }
    }
}