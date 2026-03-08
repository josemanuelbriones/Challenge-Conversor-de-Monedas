package Model;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ServicioCambio {
    private final String RUTA_BASE = "https://v6.exchangerate-api.com/v6/";
    private final String CLAVE_API = System.getenv("API_KEY");
    private final HttpClient cliente;

    public ServicioCambio() {
        this.cliente = HttpClient.newHttpClient();
    }

    public double obtenerTasaDeCambio(String monedaBase, String monedaConvertida) {
        try {
            String rutaCompleta = RUTA_BASE + CLAVE_API + "/pair/" + monedaBase + "/" + monedaConvertida;
            HttpRequest peticion = HttpRequest.newBuilder(URI.create(rutaCompleta)).build();
            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());

            if (respuesta.statusCode() == 200) {
                JsonElement elemento = JsonParser.parseString(respuesta.body());
                JsonObject objeto = elemento.getAsJsonObject();
                return objeto.get("conversion_rate").getAsDouble();
            } else {
                System.out.println("Error en la API. Código HTTP: " + respuesta.statusCode());
                return 0.0;
            }
        } catch (IOException | InterruptedException e) {
            System.out.println("Error al conectar con la API: " + e.getMessage());
            return 0.0;
        }
    }
}