package proyectomodulo21;

public class PadreFamilia {

    private String identificacion;
    private String nombre;
    private String apellidos;
    private String nombreNinoACargo;
    private String ciudad;
    private String direccion;
    private String telefono;
    private String correo;
    private boolean activo;

    public PadreFamilia() {
        this.identificacion = "";
        this.nombre = "";
        this.apellidos = "";
        this.nombreNinoACargo = "";
        this.ciudad = "";
        this.direccion = "";
        this.telefono = "";
        this.correo = "";
        this.activo = true;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombreNinoACargo() {
        return nombreNinoACargo;
    }

    public void setNombreNinoACargo(String nombreNinoACargo) {
        this.nombreNinoACargo = nombreNinoACargo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
