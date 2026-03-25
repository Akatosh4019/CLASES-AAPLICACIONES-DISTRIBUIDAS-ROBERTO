package pe.edu.upeu.dtos;

import jakarta.validation.constraints.*;

public class AlumnoRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no debe exceder los 100 caracteres")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 100, message = "El apellido no debe exceder los 100 caracteres")
    private String apellido;

    @NotBlank(message = "El código es obligatorio")
    @Size(min = 8, max = 20, message = "El código debe tener entre 8 y 20 caracteres")
    private String codigo;

    @Email(message = "El formato del correo no es válido")
    @Size(max = 150, message = "El correo no debe exceder los 150 caracteres")
    private String correo;

    // Constructor vacío
    public AlumnoRequest() {
    }

    // Constructor con parámetros
    public AlumnoRequest(String nombre, String apellido, String codigo, String correo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.codigo = codigo;
        this.correo = correo;
    }

    // Getters y Setters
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