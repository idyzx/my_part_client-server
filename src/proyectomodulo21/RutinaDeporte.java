package proyectomodulo21;

public class RutinaDeporte {

    private String descripcion;
    private String deporte;
    private String tiempoDuracion;
    private boolean activo;

    public RutinaDeporte() {
        this.descripcion = "";
        this.deporte = "";
        this.tiempoDuracion = "";
        this.activo = true;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDeporte() {
        return deporte;
    }

    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }

    public String getTiempoDuracion() {
        return tiempoDuracion;
    }

    public void setTiempoDuracion(String tiempoDuracion) {
        this.tiempoDuracion = tiempoDuracion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
