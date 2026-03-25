package pe.edu.upeu.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "curso")
public class CursoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre", length = 150, nullable = false)
    private String nombre;

    @Column(name = "codigo_curso", length = 20, unique = true, nullable = false)
    private String codigoCurso;

    @Column(name = "creditos", nullable = false)
    private Integer creditos;

    @Column(name = "descripcion", length = 255)
    private String descripcion;

    public CursoEntity() {}

    public CursoEntity(Long id, String nombre, String codigoCurso, Integer creditos, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.codigoCurso = codigoCurso;
        this.creditos = creditos;
        this.descripcion = descripcion;
    }

    // Getters y Setters...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCodigoCurso() { return codigoCurso; }
    public void setCodigoCurso(String codigoCurso) { this.codigoCurso = codigoCurso; }
    public Integer getCreditos() { return creditos; }
    public void setCreditos(Integer creditos) { this.creditos = creditos; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}