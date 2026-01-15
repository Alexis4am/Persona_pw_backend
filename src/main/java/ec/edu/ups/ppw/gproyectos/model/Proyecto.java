package ec.edu.ups.ppw.gproyectos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "TBL_PROYECTOS") 
public class Proyecto {
	
	@Id
	@Column(name ="pry_id")
	private Integer id;
	
	@ManyToOne
	@JoinColumn(name = "pry_programador_id")
	private Programador programador;
	
	@Column(name = "pry_categoria", nullable = false)
	private String categoria;
	
	@Column(name = "pry_nombre", nullable = false)
	private String nombre;
	
	@Column(name = "pry_descripcion", nullable = false)
	private String descripcion;

	

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Programador getProgramador() {
		return programador;
	}

	public void setProgramador(Programador programador) {
		this.programador = programador;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
}
