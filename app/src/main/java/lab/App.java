package lab;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicLong;

/** Tiny app under test. No runtime dependencies. */
public class App {
    private static final AtomicLong REQUESTS = new AtomicLong();

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", ex -> {
            if (!ex.getRequestURI().getPath().equals("/")) {
                send(ex, 404, "text/plain", "not found");
                return;
            }
            REQUESTS.incrementAndGet();
            send(ex, 200, "text/html", "<html><head><title>DevOps Lab</title></head>"
                    + "<body><h1 id=\"title\">DevOps Lab</h1></body></html>");
        });
        server.createContext("/health", ex -> send(ex, 200, "application/json", "{\"status\":\"UP\"}"));
        server.createContext("/version", ex -> send(ex, 200, "application/json", "{\"version\":\"1.0.0\"}"));
        server.createContext("/metrics", ex -> send(ex, 200, "text/plain; version=0.0.4",
                "# TYPE app_requests_total counter\napp_requests_total " + REQUESTS.get() + "\n"));
        server.start();
        System.out.println("Listening on " + port);
    }

    private static void send(HttpExchange ex, int code, String type, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", type);
        ex.sendResponseHeaders(code, bytes.length);
        try (var out = ex.getResponseBody()) {
            out.write(bytes);
        }
    }
}
