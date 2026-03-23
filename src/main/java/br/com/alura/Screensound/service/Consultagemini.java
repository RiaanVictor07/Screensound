package br.com.alura.Screensound.service;


import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

public class Consultagemini {
    private static final String Chave = System.getenv("GEMINI_APIKEY");
    public static String obterInformacao(String texto) {
        Client client = Client.builder().apiKey(Chave).build();

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3-flash-preview",
                        "me fale sobre o artista:  "+texto,
                        null);

        return response.text();
    }
}