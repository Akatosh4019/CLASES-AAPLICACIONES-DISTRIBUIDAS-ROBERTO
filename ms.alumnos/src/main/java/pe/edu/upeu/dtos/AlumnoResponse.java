package pe.edu.upeu.dtos;

public class AlumnoResponse {
    private Long id;
    private String nombre;
    private String apellido;
    private String codigo;
    private String correo;

    // Constructor vacío
    public AlumnoResponse() {
    }

    // Constructor con parámetros
    public AlumnoResponse(Long id, String nombre, String apellido, String codigo, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.codigo = codigo;
        this.correo = correo;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}