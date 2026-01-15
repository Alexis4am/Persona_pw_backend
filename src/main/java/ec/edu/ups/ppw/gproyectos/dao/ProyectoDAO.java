package ec.edu.ups.ppw.gproyectos.dao;

import java.util.List;

import ec.edu.ups.ppw.gproyectos.model.Programador;
import ec.edu.ups.ppw.gproyectos.model.Proyecto;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Stateless
public class ProyectoDAO {

	
	@PersistenceContext
	private EntityManager em;
	
	public void insert(Proyecto proyecto) {
		em.persist(proyecto);
	}
	
	public void update(Proyecto proyecto) {
		em.merge(proyecto);
		
	}
	public Proyecto read(String pk) {
		return em.find(Proyecto.class, pk);
	}
	
	public void delete(String pk) {
		Proyecto proyecto = read(pk);
		if (proyecto != null) {
	        em.remove(proyecto); // <--- ESTO ES LO QUE FALTA
	    }
		
	}
	
	public List<Proyecto>  getAll(){
		String jpql = "SELECT p FROM Proyecto p";
		Query q = em.createQuery(jpql, Proyecto.class);
		return q.getResultList();
	}
	
}
