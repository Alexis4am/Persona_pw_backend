package ec.edu.ups.ppw.gproyectos.business;
import java.util.List;

import ec.edu.ups.ppw.gproyectos.dao.PersonaDAO;
import ec.edu.ups.ppw.gproyectos.model.Persona;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

@Stateless
public class GestionPersonas {
	@Inject
	private PersonaDAO daoPersona;
	
	public List<Persona> getPersonas(){
		return daoPersona.getAll();
	}
	
	public Persona getPersona(String id) throws Exception {
		if(id.isEmpty() || id.length() != 10) {
			throw new Exception("Parametro incorrecto");
		}
		Persona p = daoPersona.read(id);
		return p;
	}
	
	public void crearPersona(Persona persona) throws Exception {
		if(persona.getCedula().length() != 10) {
			throw new Exception("Formato de cedula incorrecto");
		}
		
		daoPersona.insert(persona);
	}
	public void actualizarPersona(Persona persona) throws Exception {
	    if(persona.getCedula() == null || persona.getCedula().length() != 10) {
	        throw new Exception("Formato de cédula incorrecto para actualizar");
	    }
	    // Verificamos si existe antes de intentar el merge
	    if(daoPersona.read(persona.getCedula()) == null) {
	        throw new Exception("La persona con cédula " + persona.getCedula() + " no existe");
	    }
	    
	    daoPersona.update(persona);
	}
	
	public void cambiarCedula(String cedulaAnterior, Persona nuevaPersona) throws Exception {
	    // 1. Borrar el registro viejo
	    daoPersona.delete(cedulaAnterior);
	    
	    // 2. Insertar el nuevo (con la cédula nueva)
	    daoPersona.insert(nuevaPersona);
	}
	
	
}
