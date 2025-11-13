package accesoDatos;

import java.io.*;
import java.util.*;

public class UnirFichero {
	public static void main(String[] args) throws Exception {
		ListaPersonas lista1 = (ListaPersonas) new ObjectInputStream(new FileInputStream("personas1.obj")).readObject();
		ListaPersonas lista2 = (ListaPersonas) new ObjectInputStream(new FileInputStream("personas2.obj")).readObject();
		Map<String, Persona> mapa = new HashMap<>();
		for (Persona p : lista1.getPersona()) {
			mapa.put(p.getDni(), p);
		}
		for (Persona p : lista2.getPersona()) {
			if (mapa.containsKey(p.getDni())) {
				Persona existente = mapa.get(p.getDni());
				existente.setTelefono(p.getTelefono());
				existente.setEmail(p.getEmail());
			}
		}
		ListaPersonas fusionadas = new ListaPersonas();
		fusionadas.setPersonas(new ArrayList<>(mapa.values()));
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("personas.obj"))) {
			out.writeObject(fusionadas);
		}
		System.out.println(fusionadas + "\nFichero fusionado con éxito");
	}
}