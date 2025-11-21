import java.io.*;
import java.util.*;

public class QuickSort {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa la ruta del archivo de entrada:");
        String archivoEntrada = scanner.nextLine();

        List<Integer> numeros = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(archivoEntrada));
            String linea;

            while ((linea = br.readLine()) != null) {
                for (String num : linea.split("\\s+")) {
                    if (!num.isEmpty()) {
                        numeros.add(Integer.parseInt(num));
                    }
                }
            }
            br.close();

        } catch (Exception e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }
    }
}