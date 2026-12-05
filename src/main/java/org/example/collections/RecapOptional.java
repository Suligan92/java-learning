package org.example.collections;

import java.util.List;
import java.util.Optional;

public class RecapOptional {
    public static void main(String[] args) {
        List<String> names = List.of("Ana", "Mihai", "Elena");

        Optional<String> a = names.stream().filter(n -> n.startsWith("M")).findFirst();
        Optional<String> b = names.stream().filter(n -> n.startsWith("Z")).findFirst();

        System.out.println(a.map(String::length).orElse(0));
        System.out.println(b.map(String::length).orElse(0));
        System.out.println(a.orElse("nu exista"));
        if (a.isPresent()) {
            System.out.println(a.get());
        } else {
            System.out.println("nu exista");
        }

        a.ifPresent(System.out::println);
    }
}
