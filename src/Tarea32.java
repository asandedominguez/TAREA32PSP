import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Scanner;

public class Tarea32 {
    public static void main (String[] args) {
        Path fichero = Path.of("pagina.html");

        HttpClient envio = HttpClient.newHttpClient();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Dame una url: ");
        String url = scanner.nextLine();

        try {
            HttpRequest creacion = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .timeout(Duration.ofSeconds(4))
                    .build();

            HttpResponse<String> respuesta = envio.send(creacion, HttpResponse.BodyHandlers.ofString());

            int codigo = respuesta.statusCode();
            System.out.println("Estado: " + codigo);

            if (codigo >= 200 && codigo < 300) {
                System.out.println("Estado: Éxito");
            } else if (codigo >= 300 && codigo < 400) {
                System.out.println("Estado: Redirección");
            } else if (codigo >= 400 && codigo < 500) {
                System.out.println("Estado: Error del cliente");
            } else if (codigo >= 500 && codigo < 600) {
                System.out.println("Estado: Error del servidor");
            }

            System.out.println("Nº caracteres de la respuesta: " + respuesta.body().length());

            if (codigo == 200) {
                Files.writeString(fichero, respuesta.body());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] La url no tiene el formato correcto");
        } catch (HttpTimeoutException e) {
            System.out.println("[ERROR] Se ha terminado el tiempo de espera");
        } catch (IOException e) {
            System.out.println("[ERROR] No se pudo establecer una conexión");
        } catch (InterruptedException e) {
            System.out.println("[ERROR] La petición fue interrumpida");
        }
    }
}
