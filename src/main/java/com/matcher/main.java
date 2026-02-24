package com.matcher;

import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        AIService aiService = new AIService();

        // Serve the UI
        server.createContext("/", exchange -> {
            String response = getIndexHtml();
            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, response.getBytes().length);
            exchange.getResponseBody().write(response.getBytes());
            exchange.close();
        });

        // Handle the Analysis API
        server.createContext("/analyze", exchange -> {
            if ("POST".equals(exchange.getRequestMethod())) {
                String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                
                try {
                    String result = aiService.analyzeMatch(body);
                    exchange.getResponseHeaders().set("Content-Type", "application/json");
                    exchange.sendResponseHeaders(200, result.getBytes().length);
                    exchange.getResponseBody().write(result.getBytes());
                } catch (Exception e) {
                    e.printStackTrace();
                    exchange.sendResponseHeaders(500, 0);
                }
            }
            exchange.close();
        });

        server.start();
        System.out.println("🚀 Server running at http://localhost:8080");
    }

    private static String getIndexHtml() {
        return """
        <!DOCTYPE html>
        <html>
        <head>
            <title>AI Resume Matcher</title>
            <style>
                body { font-family: sans-serif; max-width: 800px; margin: auto; padding: 40px; background: #f4f4f9; }
                .card { background: white; padding: 25px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
                textarea { width: 100%; height: 150px; margin: 10px 0; padding: 10px; border: 1px solid #ccc; border-radius: 5px; }
                button { background: #007bff; color: white; border: none; padding: 12px; width: 100%; border-radius: 5px; cursor: pointer; font-size: 16px; }
                #result { display: none; margin-top: 20px; padding: 15px; background: #e9f7ef; border-radius: 5px; }
                .score { font-size: 32px; font-weight: bold; color: #28a745; text-align: center; }
            </style>
        </head>
        <body>
            <div class="card">
                <h2>Resume Matcher (Core Java)</h2>
                <textarea id="jd" placeholder="Paste Job Description here..."></textarea>
                <textarea id="resume" placeholder="Paste Resume text here..."></textarea>
                <button onclick="checkMatch()">Analyze Resume</button>
                <div id="result">
                    <div class="score" id="score">0%</div>
                    <p id="explanation"></p>
                </div>
            </div>
            <script>
                async function checkMatch() {
                    const btn = document.querySelector('button');
                    btn.innerText = 'Processing...';
                    const data = { jd: document.getElementById('jd').value, resume: document.getElementById('resume').value };
                    const res = await fetch('/analyze', { method: 'POST', body: JSON.stringify(data) });
                    const json = await res.json();
                    
                    document.getElementById('result').style.display = 'block';
                    document.getElementById('score').innerText = json.score + '% Match Score';
                    document.getElementById('explanation').innerText = json.explanation;
                    btn.innerText = 'Analyze Resume';
                }
            </script>
        </body>
        </html>
        """;
    }
}