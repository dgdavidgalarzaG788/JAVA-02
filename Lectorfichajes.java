
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Lectorfichajes {

    record Fichaje(
            String codigo,
            String jugador,
            String posicion,
            String clubOrigen,
            String clubDestino,
            double valorTraspaso,
            String tipoOperacion,
            int anioContrato
    ) {}

    public static void main(String[] args) {
        String ruta = "fichajes.json";

        try {
            String json = Files.readString(Path.of(ruta));
            List<Fichaje> fichajes = parsearFichajes(json);

            System.out.println("Total de fichajes: " + fichajes.size());
            for (Fichaje f : fichajes) {
                System.out.printf("[%s] %s (%s) | %s -> %s | %.2f | %s | Hasta %d%n",
                        f.codigo(), f.jugador(), f.posicion(), f.clubOrigen(),
                        f.clubDestino(), f.valorTraspaso(), f.tipoOperacion(), f.anioContrato());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static List<Fichaje> parsearFichajes(String json) {
        List<Fichaje> lista = new ArrayList<>();
        Matcher objetos = Pattern.compile("\\{[^{}]*\\}").matcher(json);

        while (objetos.find()) {
            String obj = objetos.group();
            lista.add(new Fichaje(
                    extraerTexto(obj, "codigo"),
                    extraerTexto(obj, "jugador"),
                    extraerTexto(obj, "posicion"),
                    extraerTexto(obj, "club_origen"),
                    extraerTexto(obj, "club_destino"),
                    Double.parseDouble(extraerNumero(obj, "valor_traspaso")),
                    extraerTexto(obj, "tipo_operacion"),
                    Integer.parseInt(extraerNumero(obj, "anio_contrato"))
            ));
        }
        return lista;
    }

    private static String extraerTexto(String obj, String campo) {
        Matcher m = Pattern.compile("\"" + campo + "\"\\s*:\\s*\"([^\"]*)\"").matcher(obj);
        return m.find() ? m.group(1) : "";
    }

    private static String extraerNumero(String obj, String campo) {
        Matcher m = Pattern.compile("\"" + campo + "\"\\s*:\\s*([0-9.]+)").matcher(obj);
        return m.find() ? m.group(1) : "0";
    }
}