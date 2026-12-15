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

        long muyGrande = Long.MAX_VALUE;
        String web = "";
        long muchoContenido = Long.MIN_VALUE;
        String webP = "";

        for (int i = 0; i < urls.size(); i++) {
            String url = urls.get(i);

            try {
                HttpRequest creacion = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET()
                        .timeout(Duration.ofSeconds(4))
                        .build();

                long media = 0;
                int contenido = 0;

                for (int e = 0; e < 3; e++) {
                    Long inicio = System.nanoTime();
                    HttpResponse<String> respuesta = envio.send(creacion, HttpResponse.BodyHandlers.ofString());
                    Long fin = System.nanoTime();
                    media += fin - inicio;

                    if (e == 0) {
                        contenido = respuesta.body().length();
                        System.out.println("Nº caracteres de la respuesta: " + contenido);
                    }
                }

                long tiempo = (media / 3) / 1000000;

                System.out.println("Tiempo medio de respuesta: " + tiempo + "ms");



                if (tiempo < muyGrande) {
                    muyGrande = tiempo;
                    web = url;
                }

                if ( contenido > muchoContenido ) {
                    muchoContenido = contenido;
                    webP = url;
                }


            } catch (Exception h) {
                System.out.println("La web no responde: " + h.getMessage());
            }

        }

        if (!web.isEmpty() || !webP.isEmpty()) {
            System.out.println("La web más rápida ha sido: " + web + "con una media de " + muyGrande + "ms");
            System.out.println("La web con más contenido ha sido: " + webP + " con " + muchoContenido + " caracteres");
        }
        else {
            System.out.println("Ninguna URL responde");
        }
    }
}


