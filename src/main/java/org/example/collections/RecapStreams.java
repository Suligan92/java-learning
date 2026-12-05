package org.example.collections;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RecapStreams {
    public static void main(String[] args) {
        List<String> words = List.of("kiwi", "pere", "mar", "ananas", "banana");

        Map<Integer, List<String>> byLen = words.stream()
                .collect(Collectors.groupingBy(String::length));

        System.out.println(byLen);
        System.out.println(byLen.get(4));
        System.out.println(byLen.get(5));
//        System.out.println(byLen.get(5).size());
//        System.out.println(byLen.getOrDefault(5, List.of()).size());
        System.out.println(byLen.getOrDefault(4, List.of()).size());
    }
}
