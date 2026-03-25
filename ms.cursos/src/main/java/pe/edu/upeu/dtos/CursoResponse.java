package pe.edu.upeu.dtos;

public class CursoResponse {
    private Long id;
    private String nombre;
    private String codigoCurso;
    private Integer creditos;
    private String descripcion;

    // CONSTRUCTOR VACÍO (Importante para la serialización JSON)
    public CursoResponse() {
    }

    // CONSTRUCTOR CON PARÁMETROS (El que usa tu Mapper)
    public CursoResponse(Long id, String nombre, String codigoCurso, Integer creditos, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.codigoCurso = codigoCurso;
        this.creditos = creditos;
        this.descripcion = descripcion;
    }

    // --- GETTERS (Indispensables para que el Mapper y el JSON funcionen) ---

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