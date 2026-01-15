package ec.edu.ups.ppw.gproyectos.services;

import java.net.URI;
import java.util.List;

import ec.edu.ups.ppw.gproyectos.business.GestionPersonas;
import ec.edu.ups.ppw.gproyectos.model.Persona;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

@Path("persona")
public class PersonasService {
	
	@Inject
	private GestionPersonas gp;
	
	@GET
	@Produces("application/json")
	public Response getListaPersona(){
		List<Persona> list = gp.getPersonas();
		return Response.ok(list).build();
	}
	
	@GET
	@Path("{id}")
	@Produces("application/json")
	public Response getPersona(@PathParam("id") String cedula) {
		Persona p;
		try {
			p = gp.getPersona(cedula);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			Error error  = new Error(500, "Error Interno", e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error).build();
		}
		
		if(p == null) {
			Error error  = new Error(500, "No encontrado", "Persona con ID " + cedula + " no encontrada");
			return Response.status(Response.Status.NOT_FOUND).encoding("Persona con ID" + cedula + "no encontrado").entity(error).build();
		}
		return Response.ok(p).build();
	}
	@POST
	@Consumes("application/json")
	@Produces("application/json")
	public Response createPersona(Persona persona, @Context UriInfo uriInfo) {
		try {
			gp.crearPersona(persona);
		} catch (Exception e) {
			e.printStackTrace();
			Error error  = new Error(500, "Error Interno", e.getMessage());
			return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error).build();
		}
		URI location = uriInfo.getAbsolutePathBuilder().path(persona.getCedula()).build();
		
		return Response.created(location).entity(persona).build();
	}
	@PUT
    @Path("update/{id}")
    @Consumes("application/json")
    @Produces("application/json")
    public Response updatePersona(@PathParam("id") String id, Persona persona) {
        try {
            // Seguridad: Validar que el ID de la URL coincida con la cédula del objeto JSON
            if (!id.equals(persona.getCedula())) {
                Error error = new Error(400, "Bad Request", "El ID de la URL no coincide con la cédula del cuerpo");
                return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
            }

            gp.actualizarPersona(persona);
            return Response.ok(persona).build(); // 200 OK con el objeto actualizado
            
        } catch (Exception e) {
            e.printStackTrace();
            Error error = new Error(500, "Error Interno", e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(error).build();
        }
    }
	
	
	
	
	
	
}
