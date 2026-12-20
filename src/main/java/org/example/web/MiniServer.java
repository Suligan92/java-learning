package org.example.web;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import org.example.tasks.Task;
import org.example.tasks.TaskManager;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class MiniServer {

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        JsonMapper mapper = JsonMapper.builder().build();

        TaskManager manager = new TaskManager();
        manager.add("Pere");
        manager.add("Mere");
        manager.markDone(2);

        server.createContext("/tasks", exchange -> {
            String method = exchange.getRequestMethod();
            String path = exchange.getRequestURI().getPath();
            System.out.println(method + " " + path);

            if (path.equals("/tasks")) {
                if (method.equals("GET")) {
                    List<TaskDto> dtos = manager.getAll().stream().map(MiniServer::toDto).toList();
                    send(exchange, 200, mapper.writeValueAsBytes(dtos));
                } else if (method.equals("POST")) {
                    CreateTaskRequest request = mapper.readValue(
                            exchange.getRequestBody().readAllBytes(), CreateTaskRequest.class);
                    if (request.title() == null || request.title().isBlank()) {
                        send(exchange, 400, "{\"error\":\"Title must not be empty\"}".getBytes(StandardCharsets.UTF_8));
                        return;
                    }
                    Task created = manager.add(request.title());
                    send(exchange, 201, mapper.writeValueAsBytes(toDto(created)));
                } else {
                    exchange.sendResponseHeaders(405, -1);
                    exchange.close();
                }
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

            Task task = manager.findById(id);
            if (task == null) {
                send(exchange, 404, "{\"error\":\"Task not found\"}".getBytes(StandardCharsets.UTF_8));
                return;
            }

            if (method.equals("GET")) {
                send(exchange, 200, mapper.writeValueAsBytes(toDto(task)));
            } else if (method.equals("PATCH")) {
                UpdateTaskRequest request = mapper.readValue(
                        exchange.getRequestBody().readAllBytes(), UpdateTaskRequest.class);
                if (!Boolean.TRUE.equals(request.done())) {
                    send(exchange, 400, "{\"error\":\"Only done=true is supported\"}".getBytes(StandardCharsets.UTF_8));
                    return;
                }
                manager.markDone(id);
                send(exchange, 200, mapper.writeValueAsBytes(toDto(task)));
            } else if (method.equals("DELETE")) {
                manager.remove(id);
                exchange.sendResponseHeaders(204, -1);
                exchange.close();
            } else {
                exchange.sendResponseHeaders(405, -1);
                exchange.close();
            }
        });

        server.start();
        System.out.println("Server pornit pe http://localhost:8080");
    }

    static TaskDto toDto(Task task) {
        return new TaskDto(task.getId(), task.getTitle(), task.isDone());
    }

    static void send(HttpExchange exchange, int status, byte[] body) throws IOException {
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(status, body.length);
        exchange.getResponseBody().write(body);
        exchange.close();
    }
}