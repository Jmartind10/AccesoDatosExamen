package accesoDatos;

import java.io.Serializable;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "personas")
@XmlAccessorType(XmlAccessType.FIELD)
public class ListaPersonas implements Serializable {

	@XmlElement(name = "persona")
	protected List<Persona> personas;

	public ListaPersonas() {
	}

	public ListaPersonas(List<Persona> personas) {
		super();
		this.personas = personas;
	}

	public List<Persona> getPersona() {
		return personas;
	}

	public void setPersonas(List<Persona> personas) {
		this.personas = personas;
	}

	@Override
	public String toString() {
		return "ListaPersonas [personas=" + personas + "]";
	}

}
