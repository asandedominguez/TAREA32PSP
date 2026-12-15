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

        for (int i = 0; i < urls.size(); i++) {
            String url = urls.get(i);

            try {
                HttpRequest creacion = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET()
                        .timeout(Duration.ofSeconds(4))
                        .build();

                long media = 0;

                for (int e = 0; e < 3; e++) {
                    Long inicio = System.nanoTime();
                    HttpResponse<String> respuesta = envio.send(creacion, HttpResponse.BodyHandlers.ofString());
                    Long fin = System.nanoTime();
                    media += fin - inicio;
                }

                System.out.println("Tiempo medio de respuesta: " + (media / 3) / 1000000);

            } catch (Exception h) {
                System.out.println(h.getMessage());
            }

        }
    }
}


        