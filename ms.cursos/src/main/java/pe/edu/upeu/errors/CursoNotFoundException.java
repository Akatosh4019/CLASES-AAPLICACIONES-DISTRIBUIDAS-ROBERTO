package pe.edu.upeu.errors;

public class CursoNotFoundException extends RuntimeException {

    // Constructor para cuando falla la búsqueda por ID (Primary Key)
    public CursoNotFoundException(Long id) {
        super("No se encontró el curso con el ID: " + id);
    }

    // Constructor para cuando falla la búsqueda por Código de Curso (el campo unique)
    public CursoNotFoundException(String codigoCurso) {
        super("No se encontró el curso con el código: " + codigoCurso);
    }
}