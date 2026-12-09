package principal;

import java.util.ArrayList;
import java.util.Collections;

public class NombresOrden {

	public static void main(String[] args) {

		ArrayList<String> nombreAl = new ArrayList<String>();

		// Lista inicial -> [0]: "Pepe", [1]: "Alba", [2]: "Aratz"
		nombreAl.add("Pepe");
		nombreAl.add("Alba");
		nombreAl.add("Aratz");

		for (String nombre : nombreAl) {
			System.out.println(nombre);

			// Compara "Alba" ('a' = 1) con "Peio" ('p' = 16).
			// 'a' va ANTES que 'p' -> da negativo (-15).
			System.out.println("Alba".compareToIgnoreCase("Peio"));

			// OJO: esto NO recorre pares; siempre compara índice 0 con índice 1.
			// Antes de ordenar: [0] es "Pepe" ('p' = 16) y [1] es "Alba" ('a' = 1).
			// 'p' va DESPUÉS que 'a' -> en las 3 vueltas de este bucle imprime +15.
			System.out.println(nombreAl.get(0).compareToIgnoreCase(nombreAl.get(1)));
		}

		// Ordena alfabéticamente la lista:
		// Queda -> [0]: "Alba", [1]: "Aratz", [2]: "Pepe"
		Collections.sort(nombreAl);

		for (String nombre : nombreAl) {
			System.out.println(nombre);
		}

		// Ahora [0] es "Alba" ('l' = 12) y [1] es "Aratz" ('r' = 18).
		// 'l' va ANTES que 'r' -> imprime -6.
		System.out.println(nombreAl.get(0).compareToIgnoreCase(nombreAl.get(1)));
	}
}