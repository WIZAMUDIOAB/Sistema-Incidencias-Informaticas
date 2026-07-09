
package modelo;

public class TipoIncidencia {
     private int idTipo;
    private String nombreTipo;
    private String descripcion;
    private String estado;

    // Constructor vacío
    public TipoIncidencia() {}

    // Constructor con parámetros
    public TipoIncidencia(int idTipo, String nombreTipo, String descripcion, String estado) {
        this.idTipo = idTipo;
        this.nombreTipo = nombreTipo;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    // Getters y Setters
    public int getIdTipo() { return idTipo; }
    public void setIdTipo(int idTipo) { this.idTipo = idTipo; }

    public String getNombreTipo() { return nombreTipo; }
    public void setNombreTipo(String nombreTipo) { this.nombreTipo = nombreTipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}

