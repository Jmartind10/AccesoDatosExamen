package accesoDatos;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
@XmlType(propOrder= {"dni","nombre","edad","telefono","email"})
@XmlAccessorType(XmlAccessType.FIELD)
public class Persona implements Serializable {

	protected String dni;
	protected String nombre;
	protected int edad;
	protected int telefono;
	protected String email;

	public Persona() {

	}

	public Persona(String dni, String nombre, int edad) {

		this.dni = dni;
		this.nombre = nombre;
		this.edad = edad;
	}

	
	
	
	public Persona(String dni, String nombre, int edad, int telefono, String email) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.edad = edad;
		this.telefono = telefono;
		this.email = email;
	}

	public String getDni() {
		return dni;
	}

	public String getNombre() {
		return nombre;
	}

	public int getEdad() {
		return edad;

	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	
	

	public int getTelefono() {
		return telefono;
	}

	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "\nPersona [dni=" + dni + ", nombre=" + nombre + ", edad=" + edad + ", telefono=" + telefono + ", email="
				+ email + "]";
	}


}
