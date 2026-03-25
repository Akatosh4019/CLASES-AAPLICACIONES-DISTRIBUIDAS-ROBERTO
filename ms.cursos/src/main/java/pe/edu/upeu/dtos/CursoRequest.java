package pe.edu.upeu.dtos;

import jakarta.validation.constraints.*;

public class CursoRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El código es obligatorio")
    private String codigoCurso;

    @NotNull(message = "Los créditos son obligatorios")
    @Min(1)
    private Integer creditos;

    private String descripcion;

    // --- CONSTRUCTOR VACÍO (Requerido para frameworks como Quarkus/Jackson) ---
    public CursoRequest() {
    }

    // --- GETTERS Y SETTERS (Sin estos, el Mapper da error) ---

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigoCurso() {
        return codigoCurso;
    }

    public void setCodigoCurso(String codigoCurso) {
        this.codigoCurso = codigoCurso;
    }

    public Integer getCreditos() {
        return creditos;
    }

    public void setCreditos(Integer creditos) {
        this.creditos = creditos;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}