package accesoDatos;

import java.io.*;

public class buscarRandom {
	public static void main(String[] args) throws Exception {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Introduce DNI: ");
		String dni = reader.readLine();

		try (RandomAccessFile raf = new RandomAccessFile("telefonos.bin", "r")) {
			boolean encontrado = false;
			while (raf.getFilePointer() < raf.length()) {
				String dniLeido = raf.readUTF();
				int telefono = raf.readInt();
				if (dniLeido.equals(dni)) {
					System.out.println("El teléfono con DNI: " + dniLeido + " es: " + telefono);
					encontrado = true;
					break;
				}
			}
			if (!encontrado) {
				System.err.println("No encontrado");
			}
		}
	}
}
