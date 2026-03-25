package pe.edu.upeu.mappers;

import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.dtos.CursoRequest;
import pe.edu.upeu.dtos.CursoResponse;
import pe.edu.upeu.entities.CursoEntity;

@ApplicationScoped
public class CursoMapper {

    public CursoEntity toEntity(CursoRequest request) {
        CursoEntity entity = new CursoEntity();
        entity.setNombre(request.getNombre());
        entity.setCodigoCurso(request.getCodigoCurso());
        entity.setCreditos(request.getCreditos());
        entity.setDescripcion(request.getDescripcion());
        return entity;
    }

    public CursoResponse toResponse(CursoEntity entity) {
        return new CursoResponse(
                entity.getId(),
                entity.getNombre(),
                entity.getCodigoCurso(),
                entity.getCreditos(),
                entity.getDescripcion()
        );
    }

    public void updateEntity(CursoEntity entity, CursoRequest request) {
        entity.setNombre(request.getNombre());
        entity.setCodigoCurso(request.getCodigoCurso());
        entity.setCreditos(request.getCreditos());
        entity.setDescripcion(request.getDescripcion());
    }
}