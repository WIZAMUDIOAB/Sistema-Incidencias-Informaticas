package modelo;
public class Area {

    private int idArea;
    private String nombreArea;

    // Constructor vacío
    public Area() {
    }

    // Constructor con parámetros
    public Area(int idArea, String nombreArea) {
        this.idArea = idArea;
        this.nombreArea = nombreArea;
    }
    // Getters y Setters
    public int getIdArea() { return idArea;
    }
    public void setIdArea(int idArea) {this.idArea = idArea;
    }
    public String getNombreArea() {return nombreArea;
    }
    public void setNombreArea(String nombreArea) {this.nombreArea = nombreArea;
    }

}