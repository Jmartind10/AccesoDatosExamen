package accesoDatos;

import java.util.ArrayList;
import java.util.List;
import java.io.*;
import com.fasterxml.jackson.databind.ObjectMapper;

public class LeerJson implements Serializable {

	public static void main(String[] args) {

		try {
			ObjectMapper mapper = new ObjectMapper();

			ListaPersonas lista = mapper.readValue(new File("personas.json"), ListaPersonas.class);

			System.out.println(lista.toString());

			ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("personas1.obj"));
			out.writeObject(lista);
			out.close();
			System.out.println("Datos guardados correctamente");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
