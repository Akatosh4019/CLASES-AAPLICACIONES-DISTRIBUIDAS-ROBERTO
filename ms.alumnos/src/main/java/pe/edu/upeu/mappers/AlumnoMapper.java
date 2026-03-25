package pe.edu.upeu.mappers;

import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.dtos.AlumnoRequest;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.entities.AlumnoEntity;

@ApplicationScoped
public class AlumnoMapper {

    public AlumnoEntity toEntity(AlumnoRequest request) {
        AlumnoEntity entity = new AlumnoEntity();
        entity.setNombre(request.getNombre());
        entity.setApellido(request.getApellido());
        entity.setCodigo(request.getCodigo());
        entity.setCorreo(request.getCorreo());
        return entity;
    }

    public AlumnoResponse toResponse(AlumnoEntity entity) {
        return new AlumnoResponse(
                entity.getId(),
                entity.getNombre(),
                entity.getApellido(),
                entity.getCodigo(),
                entity.getCorreo()
        );
    }

    public void updateEntity(AlumnoEntity entity, AlumnoRequest request) {
        entity.setNombre(request.getNombre());
        entity.setApellido(request.getApellido());
        entity.setCodigo(request.getCodigo());
        entity.setCorreo(request.getCorreo());
    }
}