package pe.edu.upeu.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import pe.edu.upeu.dtos.CursoRequest;
import pe.edu.upeu.dtos.CursoResponse;
import pe.edu.upeu.entities.CursoEntity;
import pe.edu.upeu.errors.CursoNotFoundException;
import pe.edu.upeu.mappers.CursoMapper;
import pe.edu.upeu.repositories.CursoRepository;

import java.util.List;

@ApplicationScoped
public class CursoService {

    private final CursoRepository cursoRepository;
    private final CursoMapper cursoMapper;

    // Inyección por constructor para consistencia con AlumnoService
    public CursoService(CursoRepository cursoRepository, CursoMapper cursoMapper) {
        this.cursoRepository = cursoRepository;
        this.cursoMapper = cursoMapper;
    }

    public List<CursoResponse> listarTodos() {
        return cursoRepository.listarTodos()
                .stream()
                .map(cursoMapper::toResponse)
                .toList();
    }

    public CursoResponse buscarPorId(Long id) {
        CursoEntity entity = cursoRepository.buscarPorId(id)
                .orElseThrow(() -> new CursoNotFoundException(id));

        return cursoMapper.toResponse(entity);
    }

    public CursoResponse buscarPorCodigo(String codigo) {
        CursoEntity entity = cursoRepository.buscarPorCodigo(codigo)
                .orElseThrow(() -> new CursoNotFoundException(codigo));

        return cursoMapper.toResponse(entity);
    }

    @Transactional
    public CursoResponse crear(CursoRequest request) {
        CursoEntity entity = cursoMapper.toEntity(request);
        cursoRepository.persist(entity);
        return cursoMapper.toResponse(entity);
    }

    @Transactional
    public CursoResponse actualizar(Long id, CursoRequest request) {
        CursoEntity entity = cursoRepository.buscarPorId(id)
                .orElseThrow(() -> new CursoNotFoundException(id));

        cursoMapper.updateEntity(entity, request);
        // En Hibernate/Panache, los cambios en una entidad gestionada (Managed)
        // se guardan automáticamente al finalizar la transacción.
        return cursoMapper.toResponse(entity);
    }

    @Transactional
    public void eliminar(Long id) {
        CursoEntity entity = cursoRepository.buscarPorId(id)
                .orElseThrow(() -> new CursoNotFoundException(id));

        cursoRepository.delete(entity);
    }

    public List<CursoResponse> buscarPorNombre(String nombre) {
        return cursoRepository.buscarPorNombre(nombre)
                .stream()
                .map(cursoMapper::toResponse)
                .toList();
    }
}