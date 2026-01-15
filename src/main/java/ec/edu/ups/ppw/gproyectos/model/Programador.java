package ec.edu.ups.ppw.gproyectos.model;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "TBL_PROGRAMADORES") 
public class Programador {
	
	@Id
	@Column(name ="pro_id")
	private String id;
	
	@OneToOne(fetch = FetchType.LAZY)
	@MapsId
	@JoinColumn(name = "fk_programador_id", unique = true)
	@JsonbTransient
	private Persona persona;
	
	@Column(name = "pro_especialidad")
	private String especialidad;
	
	@Column(name = "pro_biografia")
	private String biografiaBreve;
	
	@Column(name = "pro_telefono")
	private String telefono;
	
	@Column(name = "pro_linkedin")
	private String linkedin;
	
	@Column(name = "pro_activo", nullable = false)
	
	private Boolean activo = true;
	
	

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Persona getPersona() {
		return persona;
	}

	public void setPersona(Persona persona) {
		this.persona = persona;
	}
	

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public String getBiografiaBreve() {
		return biografiaBreve;
	}

	public void setBiografiaBreve(String biografiaBreve) {
		this.biografiaBreve = biografiaBreve;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getLinkedin() {
		return linkedin;
	}

	public void setLinkedin(String linkedin) {
		this.linkedin = linkedin;
	}

	public Boolean getActivo() {
		return activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
	}
	
	
}
