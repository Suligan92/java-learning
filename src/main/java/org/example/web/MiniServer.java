package org.example.web;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class MiniServer {

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        JsonMapper mapper = JsonMapper.builder().build();

        server.createContext("/tasks", exchange -> {
            String method = exchange.getRequestMethod();
            String path = exchange.getRequestURI().getPath();
            System.out.println(method + " " + path);

            if (!method.equals("GET")) {
                exchange.sendResponseHeaders(405, -1);
                exchange.close();
                return;
            }

            List<TaskDto> tasks = List.of(
                    new TaskDto(1, "Pere", false),
                    new TaskDto(2, "Mere", true));

            if (path.equals("/tasks")) {
                send(exchange, 200, mapper.writeValueAsBytes(tasks));
                return;
            }

            String idText = path.substring("/tasks/".length());
            int id;
            try {
                id = Integer.parseInt(idText);
            } catch (NumberFormatException e) {
                send(exchange, 400, "{\"error\":\"Id must be a number\"}".getBytes(StandardCharsets.UTF_8));
                return;
            }

            for (TaskDto task : tasks) {
                if (task.id() == id) {
                    send(exchange, 200, mapper.writeValueAsBytes(task));
                    return;
                }
            }

            send(exchange, 404, "{\"error\":\"Task not found\"}".getBytes(StandardCharsets.UTF_8));
        });

        server.start();
        System.out.println("Server pornit pe http://localhost:8080");
    }

    static void send(HttpExchange exchange, int status, byte[] body) throws IOException {
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(status, body.length);
        exchange.getResponseBody().write(body);
        exchange.close();
    }
}