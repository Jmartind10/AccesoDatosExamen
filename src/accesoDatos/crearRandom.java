package accesoDatos;

import java.io.*;

public class crearRandom {
	public static void main(String[] args) throws Exception {
		ListaPersonas lista = (ListaPersonas) new ObjectInputStream(new FileInputStream("personas.obj")).readObject();
		try (RandomAccessFile raf = new RandomAccessFile("telefonos.bin", "rw")) {
			for (Persona p : lista.getPersona()) {
				raf.writeUTF(p.getDni());
				raf.writeInt(p.getTelefono());
				System.out.println(p.getTelefono());
			}
			System.out.println(lista + "\nFichero generado con éxito. ");

		}
	}
}
