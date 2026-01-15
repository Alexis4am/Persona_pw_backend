package ec.edu.ups.ppw.gproyectos.dao;

import java.util.List;

import ec.edu.ups.ppw.gproyectos.model.Persona;
import ec.edu.ups.ppw.gproyectos.model.Programador;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Stateless
public class ProgramadorDAO {
	
	@PersistenceContext
	private EntityManager em;
	
	public void insert(Programador programador) {
		em.persist(programador);
	}
	
	public void update(Programador programdor) {
		em.merge(programdor);
		
	}
	public Programador read(String pk) {
		return em.find(Programador.class, pk);
	}
	
	public void delete(String pk) {
		Programador programador = read(pk);
		if (programador != null) {
	        em.remove(programador); 
	    }
	}
	
	public List<Programador>  getAll(){
		String jpql = "SELECT p FROM Programador p";
		Query q = em.createQuery(jpql, Programador.class);
		return q.getResultList();
	}
	

}
