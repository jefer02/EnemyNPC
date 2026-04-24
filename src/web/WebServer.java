package web;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import core.GameSnapshot;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class WebServer {

    private final int port;
    private final GameController controller;

    public WebServer(int port) {
        this.port = port;
        this.controller = new GameController();
    }

    public void start() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
            server.createContext("/", new StaticFileHandler());
            server.createContext("/api/status", new StatusHandler(controller));
            server.createContext("/api/action", new ActionHandler(controller));
            server.setExecutor(null);
            server.start();

            System.out.println("Servidor iniciado en http://localhost:" + port);
            System.out.println("Frontend en /frontend/index.html");
        } catch (IOException exception) {
            throw new RuntimeException("Failed to start HTTP server", exception);
        }
    }

    private static class StatusHandler implements HttpHandler {

        private final GameController controller;

        private StatusHandler(GameController controller) {
            this.controller = controller;
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"GET".equals(exchange.getRequestMethod())) {
                sendJson(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }
            GameSnapshot snapshot = controller.getSnapshot();
            sendJson(exchange, 200, toJson(snapshot));
        }
    }

    private static class ActionHandler implements HttpHandler {

        private final GameController controller;

        private ActionHandler(GameController controller) {
            this.controller = controller;
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equals(exchange.getRequestMethod())) {
                sendJson(exchange, 405, "{\"error\":\"Method not allowed\"}");
                return;
            }

            String query = exchange.getRequestURI().getRawQuery();
            Map<String, String> params = parseQuery(query == null ? "" : query);
            String action = params.getOrDefault("type", "");

            GameSnapshot snapshot = controller.executeAction(action);
            sendJson(exchange, 200, toJson(snapshot));
        }
    }

    private static class StaticFileHandler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String requestPath = exchange.getRequestURI().getPath();
            if ("/".equals(requestPath)) {
                requestPath = "/frontend/index.html";
            }

            Path root = Path.of(System.getProperty("user.dir"));
            Path target = root.resolve(requestPath.substring(1)).normalize();

            if (!target.startsWith(root) || !Files.exists(target) || Files.isDirectory(target)) {
                sendText(exchange, 404, "Not Found", "text/plain; charset=utf-8");
                return;
            }

            byte[] data = Files.readAllBytes(target);
            sendBytes(exchange, 200, data, contentTypeFor(target.getFileName().toString()));
        }
    }

    private static Map<String, String> parseQuery(String query) {
        Map<String, String> result = new HashMap<>();
        if (query.isBlank()) {
            return result;
        }
        String[] pairs = query.split("&");
        for (String pair : pairs) {
            String[] parts = pair.split("=", 2);
            String key = decode(parts[0]);
            String value = parts.length > 1 ? decode(parts[1]) : "";
            result.put(key, value);
        }
        return result;
    }

    private static String decode(String value) {
        return URLDecoder.decode(value, StandardCharsets.UTF_8);
    }

    private static String toJson(GameSnapshot snapshot) {
        return "{" +
                "\"enemyName\":\"" + escape(snapshot.getEnemyName()) + "\"," +
                "\"enemyState\":\"" + escape(snapshot.getEnemyState()) + "\"," +
                "\"enemyHealth\":" + snapshot.getEnemyHealth() + "," +
                "\"enemyMaxHealth\":" + snapshot.getEnemyMaxHealth() + "," +
                "\"enemyX\":" + round(snapshot.getEnemyX()) + "," +
                "\"enemyY\":" + round(snapshot.getEnemyY()) + "," +
                "\"playerName\":\"" + escape(snapshot.getPlayerName()) + "\"," +
                "\"playerHealth\":" + snapshot.getPlayerHealth() + "," +
                "\"playerX\":" + round(snapshot.getPlayerX()) + "," +
                "\"playerY\":" + round(snapshot.getPlayerY()) + "," +
                "\"distance\":" + round(snapshot.getDistance()) + "," +
                "\"tick\":" + snapshot.getTick() +
                "}";
    }

    private static double round(double value) {
        return Math.round(value * 10.0) / 10.0;
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private static void sendJson(HttpExchange exchange, int status, String body) throws IOException {
        sendBytes(exchange, status, body.getBytes(StandardCharsets.UTF_8), "application/json; charset=utf-8");
    }

    private static void sendText(HttpExchange exchange, int status, String body, String contentType) throws IOException {
        sendBytes(exchange, status, body.getBytes(StandardCharsets.UTF_8), contentType);
    }

    private static void sendBytes(HttpExchange exchange, int status, byte[] body, String contentType) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(status, body.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(body);
        }
    }

    private static String contentTypeFor(String fileName) {
        if (fileName.endsWith(".html")) {
            return "text/html; charset=utf-8";
        }
        if (fileName.endsWith(".css")) {
            return "text/css; charset=utf-8";
        }
        if (fileName.endsWith(".js")) {
            return "application/javascript; charset=utf-8";
        }
        return "application/octet-stream";
    }
}
