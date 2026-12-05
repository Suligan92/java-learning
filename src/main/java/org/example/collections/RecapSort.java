package org.example.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class RecapSort {
    static void main(String[] args) {

        List<String> words = new ArrayList<>(List.of("kiwi", "pere", "banana", "mar", "ananas"));

        words.sort(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println(words);

        words.sort(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()).reversed());
        System.out.println(words);


    }

}

