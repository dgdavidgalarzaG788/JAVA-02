import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        try {
            String nombreArchivo = "datos.txt";
            String[] datos = Files.readAllLines(Path.of(nombreArchivo)).toArray(new String[0]);

            int contador = 1;
            for (String linea : datos) {
                if (!linea.trim().isEmpty()) {
                    String[] partes = linea.trim().split(";");

                    String codigo = partes[0].trim();
                    String nombre = partes[1].trim();
                    String laboratorio = partes[2].trim();
                    int cantidad = Integer.parseInt(partes[3].trim());
                    double precio = Double.parseDouble(partes[4].trim());

                    Medicina medicina = new Medicina(codigo, nombre, laboratorio, precio, cantidad);

                    System.out.println(
                        contador + " - " +
                        medicina.getCodigo() + ": " +
                        medicina.getNombre() + " " +
                        medicina.getLaboratorio()
                    );
                    contador++;
                }
            }
        } catch (Exception e) {
            System.out.println("Error al leer o procesar los datos del archivo: " + e.getMessage());
        }
    }
}