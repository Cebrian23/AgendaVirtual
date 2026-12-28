package service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

@Service
public class APIsNinja {
	private String apiKey;

    public APIsNinja(@Value("${api.ninjas.key}") String apiKey) {
        this.apiKey = apiKey;
    }
	
	public Boolean validarEmail(String email) {		
		if (apiKey == null || apiKey.isBlank()) {
		    throw new IllegalStateException("No se ha configurado API_KEY");
		}
		
		String emailUrl = "https://api.api-ninjas.com/v1/validateemail?email=" + email;
		
		HttpClient client = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(emailUrl))
                .header("X-Api-Key", apiKey)
                .GET()
                .build();
		
		try {
			HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());
			
			System.out.println(response.statusCode());
			System.out.println(response.body());
			
			JsonObject responseJSON = JsonParser.parseString(response.body()).getAsJsonObject();
						
			return responseJSON.get("is_valid").getAsBoolean();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return false;
	}
	
	public Boolean validarTelefono(String prefijo, String numero) {
		if (apiKey == null || apiKey.isBlank()) {
		    throw new IllegalStateException("No se ha configurado API_KEY");
		}
		
		String phoneUrl = "https://api-ninjas.com/api/validatephone?number=" + prefijo + numero;
		
		HttpClient client = HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(phoneUrl))
                .header("X-Api-Key", apiKey)
                .GET()
                .build();
		
		try {
			HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());
			
			System.out.println(response.statusCode());
			System.out.println(response.body());
			
			JsonObject responseJSON = JsonParser.parseString(response.body()).getAsJsonObject();
						
			return responseJSON.get("is_valid").getAsBoolean();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return false;
	}
}
