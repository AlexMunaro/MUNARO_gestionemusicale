import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.util.List;

public class ApiClient {
    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();
    private final String baseUrl = "http://localhost:4567/api";


    public void getAllArtists() {
        String url = baseUrl + "/artisti";

        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                Type listType = new TypeToken<List<Artista>>(){}.getType();
                List<Artista> Artists = gson.fromJson(response.body(), listType);

                for (Artista a : Artists) {
                    System.out.println(a.getId() + " - " + a.getNome() + " (" + a.getGenere() + ")");
                }
            } else {
                System.out.println("Errore: " + response.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Errore durante la richiesta: " + e.getMessage());
        }
    }


    public void getArtistById(int id) {
        String url = baseUrl + "/artisti/" + id;

        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                Artista artist = gson.fromJson(response.body(), Artista.class);
                System.out.println("Nome: " + artist.getNome());
                System.out.println("Paese: " + artist.getPaese());
                System.out.println("Genere: " + artist.getGenere());
                System.out.println("Canzoni:");
                if (artist.getCanzoni() != null) {
                    for (Canzone s : artist.getCanzoni()) {
                        System.out.println("  - " + s.getTitolo() + " (" + s.getAnnoPubblicazione() + ")");
                    }
                }
            } else if (response.statusCode() == 404) {
                System.out.println("Artista non trovato.");
            } else {
                System.out.println("Errore: " + response.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Errore durante la richiesta: " + e.getMessage());
        }
    }


    public void getAllSongs() {
        String url = baseUrl + "/canzoni";

        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                Type listType = new TypeToken<List<Canzone>>(){}.getType();
                List<Canzone> songs = gson.fromJson(response.body(), listType);

                for (Canzone s : songs) {
                    System.out.println(s.getTitolo() + " - " + s.getArtista().getNome());
                }
            } else {
                System.out.println("Errore: " + response.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Errore durante la richiesta: " + e.getMessage());
        }
    }


    public void createArtist(String nome, String paese, String genere) {
        String url = baseUrl + "/artisti";

        Artista newArtist = new Artista();
        newArtist.setNome(nome);
        newArtist.setPaese(paese);
        newArtist.setGenere(genere);

        String jsonBody = gson.toJson(newArtist);

        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 201) {
                Artista created = gson.fromJson(response.body(), Artista.class);
                System.out.println("Artista creato: " + created.getId() + " - " + created.getNome());
            } else {
                System.out.println("Errore: " + response.statusCode());
                System.out.println("Risposta: " + response.body());
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Errore durante la richiesta: " + e.getMessage());
        }
    }

    public void updateArtist(int id, String nome, String paese, String genere) {
        String url = baseUrl + "/artisti/" + id;

        Artista updatedArtist = new Artista();
        updatedArtist.setNome(nome);
        updatedArtist.setPaese(paese);
        updatedArtist.setGenere(genere);

        String jsonBody = gson.toJson(updatedArtist);

        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .uri(URI.create(url))
                .PUT(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                Artista artist = gson.fromJson(response.body(), Artista.class);
                System.out.println("Artista aggiornato: " + artist.getId() + " - " + artist.getNome());
            } else if (response.statusCode() == 404) {
                System.out.println("Artista non trovato.");
            } else {
                System.out.println("Errore: " + response.statusCode());
                System.out.println("Risposta: " + response.body());
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Errore durante la richiesta: " + e.getMessage());
        }
    }

    public void deleteArtist(int id) {
        String url = baseUrl + "/artisti/" + id;

        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .uri(URI.create(url))
                .DELETE()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 204) {
                System.out.println("Artista eliminato correttamente.");
            } else {
                System.out.println("Errore: " + response.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Errore durante la richiesta: " + e.getMessage());
        }
    }
}
