package pe.edu.upeu.resources;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import pe.edu.upeu.dtos.CursoRequest;
import pe.edu.upeu.dtos.CursoResponse;
import pe.edu.upeu.services.CursoService;

import java.net.URI;
import java.util.List;

@Path("/api/cursos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CursoResource {

    private final CursoService cursoService;

    // Inyección por constructor: La mejor práctica en Quarkus/CDI
    public CursoResource(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GET
    public List<CursoResponse> listar() {
        return cursoService.listarTodos();
    }

    @GET
    @Path("/{id}")
    public CursoResponse obtenerPorId(@PathParam("id") Long id) {
        return cursoService.buscarPorId(id);
    }

    @GET
    @Path("/codigo/{codigo}")
    public CursoResponse obtenerPorCodigo(@PathParam("codigo") String codigo) {
        return cursoService.buscarPorCodigo(codigo);
    }

    @GET
    @Path("/buscar")
    public List<CursoResponse> buscarPorNombre(@QueryParam("nombre") String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return cursoService.listarTodos();
        }
        // Nota: Asegúrate de tener este método en tu Service
        return cursoService.listarTodos().stream()
                .filter(c -> c.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .toList();
    }

    @POST
    public Response crear(@Valid CursoRequest request) {
        CursoResponse response = cursoService.crear(request);
        // Devuelve 201 Created con la ubicación del nuevo recurso
        return Response.created(URI.create("/api/cursos/" + response.getId()))
                .entity(response)
                .build();
    }

    @PUT
    @Path("/{id}")
    public CursoResponse actualizar(@PathParam("id") Long id, @Valid CursoRequest request) {
        return cursoService.actualizar(id, request);
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Long id) {
        cursoService.eliminar(id);
        return Response.noContent().build();
    }
}