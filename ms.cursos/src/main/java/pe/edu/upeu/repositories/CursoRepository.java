package pe.edu.upeu.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.entities.CursoEntity;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class CursoRepository implements PanacheRepository<CursoEntity> {

    public List<CursoEntity> listarTodos() {
        return listAll();
    }

    public Optional<CursoEntity> buscarPorId(Long id) {
        return findByIdOptional(id);
    }

    public List<CursoEntity> buscarPorNombre(String nombre) {
        // Busca coincidencias parciales ignorando mayúsculas/minúsculas
        return find("lower(nombre) like lower(?1)", "%" + nombre + "%").list();
    }

    // Método para buscar por el código único del curso (ej. "MAT-101")
    public Optional<CursoEntity> buscarPorCodigo(String codigoCurso) {
        return find("codigoCurso", codigoCurso).firstResultOptional();
    }
}