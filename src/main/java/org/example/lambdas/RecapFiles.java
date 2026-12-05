package org.example.lambdas;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class RecapFiles {
    public static void main(String[] args) throws IOException {
        Path p = Path.of("test.txt");
        Files.write(p, List.of("c", "a;1"));

        List<String> lines = Files.readAllLines(p);
        for (String l : lines) {
            String[] parts = l.split(";");
            if (parts.length < 2) {
                System.out.println("Linie invalida: " + l);
                continue;
            }
            System.out.println(parts[0] + " -> " + Integer.parseInt(parts[1]) * 10);
        }
    }
}

