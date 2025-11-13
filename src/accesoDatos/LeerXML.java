package accesoDatos;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import java.io.*;

public class LeerXML {
	public static void main(String[] args) throws Exception {

		JAXBContext contexto = JAXBContext.newInstance(ListaPersonas.class);
		Unmarshaller um = contexto.createUnmarshaller();

		ListaPersonas lista = (ListaPersonas) um.unmarshal(new File("personas.xml"));

		for (Persona p : lista.getPersona()) {
			try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("personas2.obj"))) {
				out.writeObject(lista);
			}
			System.out.println("Los datos de la lista son: " + lista);
		}

	}
}
