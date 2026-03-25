package pe.edu.upeu.errors;

public class AlumnoNotFoundException extends RuntimeException {

    public AlumnoNotFoundException(Long id) {
        super("No existe el alumno con el id: " + id);
    }

    // Opcional: Constructor por código de alumno (muy útil en sistemas universitarios)
    public AlumnoNotFoundException(String codigo) {
        super("No existe el alumno con el código: " + codigo);
    }
}