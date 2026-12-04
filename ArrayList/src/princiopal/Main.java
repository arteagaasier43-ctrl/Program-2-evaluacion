package princiopal;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 1. Crear el ArrayList
        ArrayList<String> frutas = new ArrayList<>();

        // 2. Añadir elementos
        frutas.add("Manzana");
        frutas.add("Banana");
        frutas.add("Naranja");

        // 3. Acceder, modificar y eliminar
        System.out.println(frutas.get(0)); // Manzana
        frutas.set(1, "Fresa");            // Cambia "Banana" por "Fresa"
        frutas.remove("Naranja");          // Elimina "Naranja"

        // 4. Recorrerlo y ver tamaño
        for (String fruta : frutas) {
            System.out.println(fruta);
        }
        System.out.println("Total: " + frutas.size());
    }
}