import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Tarea32 {
    public static void main (String[] args) {
        HttpClient envio = HttpClient.newHttpClient();

        Scanner peticion = new Scanner(System.in);
        System.out.println("Dame la primera URL: ");
        String url1 = peticion.nextLine();
        System.out.println("Dame la segunda URL: ");
        String url2 = peticion.nextLine();

        List<String> urls = new ArrayList<>();
        urls.add(url1);
        urls.add(url2);

        try {
            for (int i = 0; i <= urls.toArray().length; i++) {
                String url = urls.get(i);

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
            }


        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
