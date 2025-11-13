package accesoDatos;

import java.io.*;

public class CrearCSV {
	public static void main(String[] args) throws Exception {
		ListaPersonas lista = (ListaPersonas) new ObjectInputStream(new FileInputStream("personas.obj")).readObject();
		try (PrintWriter writer = new PrintWriter(new FileWriter("contactos.csv"))) {
			for (Persona p : lista.getPersona()) {
				writer.println(p.getDni() + ";" + p.getNombre() + ";" + p.getEdad() + ";" + p.getTelefono() + ";"
						+ p.getEmail() + ";");
			}
			System.out.println("Fichero generado con éxito");
		}
	}
}
