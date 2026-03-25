package pe.edu.upeu.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import pe.edu.upeu.dtos.AlumnoRequest;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.entities.AlumnoEntity;
import pe.edu.upeu.errors.AlumnoNotFoundException;
import pe.edu.upeu.mappers.AlumnoMapper;
import pe.edu.upeu.repositories.AlumnoRepository;

import java.util.List;

@ApplicationScoped
public class AlumnoService {

    private final AlumnoRepository alumnoRepository;
    private final AlumnoMapper alumnoMapper;

    public AlumnoService(AlumnoRepository alumnoRepository, AlumnoMapper alumnoMapper) {
        this.alumnoRepository = alumnoRepository;
        this.alumnoMapper = alumnoMapper;
    }

    public List<AlumnoResponse> listar() {
        return alumnoRepository.listarTodos()
                .stream()
                .map(alumnoMapper::toResponse)
                .toList();
    }

    public AlumnoResponse obtenerPorId(Long id) {
        AlumnoEntity entity = alumnoRepository.buscarPorId(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));

        return alumnoMapper.toResponse(entity);
    }

    @Transactional
    public AlumnoResponse registrar(AlumnoRequest request) {
        AlumnoEntity entity = alumnoMapper.toEntity(request);
        alumnoRepository.persist(entity);
        return alumnoMapper.toResponse(entity);
    }

    @Transactional
    public AlumnoResponse actualizar(Long id, AlumnoRequest request) {
        AlumnoEntity entity = alumnoRepository.buscarPorId(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));

        alumnoMapper.updateEntity(entity, request);
        return alumnoMapper.toResponse(entity);
    }

    @Transactional
    public void eliminar(Long id) {
        AlumnoEntity entity = alumnoRepository.buscarPorId(id)
                .orElseThrow(() -> new AlumnoNotFoundException(id));

        alumnoRepository.delete(entity);
    }

    public List<AlumnoResponse> buscarPorNombre(String nombre) {
        return alumnoRepository.buscarPorNombre(nombre)
                .stream()
                .map(alumnoMapper::toResponse)
                .toList();
    }
}