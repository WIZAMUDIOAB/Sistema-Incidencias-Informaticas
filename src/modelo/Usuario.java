package modelo;

public class Usuario {
    private int idUsuario;
    private int idEmpleado;
    private String username;
    private String password;
    private int idRol;
    private int activo;

    // Constructores
    public Usuario() {}

    public Usuario(int idUsuario, int idEmpleado, String username, String password, int idRol, int activo) {
        this.idUsuario = idUsuario;
        this.idEmpleado = idEmpleado;
        this.username = username;
        this.password = password;
        this.idRol = idRol;
        this.activo = activo;
    }

    // Getters y Setters
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdEmpleado() { return idEmpleado; }
    public void setIdEmpleado(int idEmpleado) { this.idEmpleado = idEmpleado; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public int getIdRol() { return idRol; }
    public void setIdRol(int idRol) { this.idRol = idRol; }

    public int getActivo() { return activo; }
    public void setActivo(int activo) { this.activo = activo; }
}