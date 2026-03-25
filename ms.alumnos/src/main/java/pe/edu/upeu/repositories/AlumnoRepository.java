package pe.edu.upeu.repositories;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.entities.AlumnoEntity;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class AlumnoRepository implements PanacheRepository<AlumnoEntity> {

    public List<AlumnoEntity> listarTodos() {
        return listAll();
    }

    public Optional<AlumnoEntity> buscarPorId(Long id) {
        return findByIdOptional(id);
    }

    public List<AlumnoEntity> buscarPorNombre(String nombre) {
        return find("lower(nombre) like lower(?1)", "%" + nombre + "%").list();
    }

    // Método extra muy útil para sistemas académicos
    public Optional<AlumnoEntity> buscarPorCodigo(String codigo) {
        return find("codigo", codigo).firstResultOptional();
    }
}