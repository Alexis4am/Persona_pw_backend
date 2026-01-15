package ec.edu.ups.ppw.gproyectos.business;

import ec.edu.ups.ppw.gproyectos.dao.PersonaDAO;
import ec.edu.ups.ppw.gproyectos.dao.ProgramadorDAO;
import ec.edu.ups.ppw.gproyectos.dao.ProyectoDAO;
import ec.edu.ups.ppw.gproyectos.model.Persona;
import ec.edu.ups.ppw.gproyectos.model.Programador;
import ec.edu.ups.ppw.gproyectos.model.Proyecto;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.inject.Inject;

import java.util.ArrayList;
import java.util.List;
@Singleton
@Startup
public class Demo {
	
	@Inject
	private PersonaDAO daoPersona;
	@Inject
	private ProgramadorDAO daoProgramador;
	@Inject
	private ProyectoDAO daoProyecto;
	
	@PostConstruct
	public void init() {
		
		Persona p = new Persona();
		p.setCedula("0103709911");
		p.setNombre("Christian");
		p.setDireccion("Monay");
		
		daoPersona.insert(p);
		
		//INSERT DE PROGRAMADOR 
		Programador pro = new Programador();
		pro.setPersona(p);
		pro.setEspecialidad("Java");
		pro.setBiografiaBreve("Le gustan las gomitas");
		pro.setTelefono("099 970 8095");
		pro.setLinkedin("www.el_link.com");
		pro.setActivo(true);
		daoProgramador.insert(pro);
		//INSERT DE PROYECTO
		Proyecto pry = new Proyecto();
		pry.setId(1);
		pry.setProgramador(pro);
		pry.setCategoria("La mejor");
		pry.setNombre("EL POLLO");
		pry.setDescripcion("Alitas de pollito");
		daoProyecto.insert(pry);
		
		List<Persona> listPersonas= daoPersona.getAll();
		List<Programador> listProgramadores= daoProgramador.getAll();
		List<Proyecto> listProyecto= daoProyecto.getAll();
		
		System.out.println("PERSONAS-----------");
		for(Persona i: listPersonas) {
			System.out.println(i.getNombre());
		}
		System.out.println("PROGRAMADORES-----------");
		for(Programador i: listProgramadores) {
			System.out.println(i.getBiografiaBreve());
		}
		System.out.println("PROYECTOS-----------");
		for(Proyecto i: listProyecto) {
			System.out.println(i.getNombre());
		}
		
	}
	
}
//PROBAR EN 2 OTROS, INSERTAR Y MOSTRAR VALORES (GETALL() y despues iterar)
//