package com.pact.automation.provider;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class SimpleUserServiceApp {

    private static final Logger logger =
            LoggerFactory.getLogger(SimpleUserServiceApp.class);

    private HttpServer server;

    public void start(int port) throws IOException {
        server = HttpServer.create(
                new InetSocketAddress(port), 0);

        server.createContext("/users/2", exchange -> {
            String response = """
                    {
                        "id": 2,
                        "email": "janet.weaver@reqres.in",
                        "firstName": "Janet",
                        "lastName": "Weaver"
                    }
                    """;
            sendResponse(exchange, 200, response);
        });

        server.setExecutor(null);
        server.start();
        logger.info("Simple UserService started on port {}",
                port);
    }

    public void stop() {
        if (server != null) {
            server.stop(0);
            logger.info("Simple UserService stopped");
        }
    }

    private void sendResponse(HttpExchange exchange,
                              int statusCode,
                              String body) throws IOException {
        exchange.getResponseHeaders()
                .add("Content-Type", "application/json");
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}