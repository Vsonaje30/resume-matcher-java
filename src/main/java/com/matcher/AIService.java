package com.matcher;

import java.net.URI;
import java.net.http.*;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class AIService {
    private static final String API_KEY = "AIzaSyBe7EgPVZ2BiBzI0gBOqzTMxUFlosq0eug"; // Get one at aistudio.google.com
    private static final String URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + API_KEY;

    public String analyzeMatch(String jsonInput) throws Exception {
        JsonObject inputObj = JsonParser.parseString(jsonInput).getAsJsonObject();
        String jd = inputObj.get("jd").getAsString();
        String resume = inputObj.get("resume").getAsString();

        String prompt = "Compare this Resume and JD. Return ONLY JSON: {\"score\": 85, \"explanation\": \"short justification\"}. " + "JD: " + jd + " Resume: " + resume;

        // Structured JSON for Gemini API
        String requestBody = "{ \"contents\": [{ \"parts\":[{ \"text\": \"" + prompt.replace("\"", "\\\"").replace("\n", " ") + "\" }] }] }";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        // Extracting text from Gemini response structure
        JsonObject resJson = JsonParser.parseString(response.body()).getAsJsonObject();
        String aiRawText = resJson.get("candidates").getAsJsonArray().get(0).getAsJsonObject().get("content").getAsJsonObject().get("parts").getAsJsonArray().get(0).getAsJsonObject().get("text").getAsString().trim();

        return aiRawText; // This returns the {"score": 85...} JSON
    }
}