package org.example.web;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import tools.jackson.databind.json.JsonMapper;

public class HttpDemo {

    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://jsonplaceholder.typicode.com/posts/1"))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        int status = response.statusCode();
        if (status == 200) {
            JsonMapper mapper = JsonMapper.builder().build();
            PostDto post = mapper.readValue(response.body(), PostDto.class);
            System.out.println(post.id());
            System.out.println(post.title());
        } else {
            System.out.println("Eroare, status: " + status);
        }
    }
}