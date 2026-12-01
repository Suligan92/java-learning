package org.example.lambdas;

import org.example.tasks.Task;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamAdvancedDemo {
    public static void main(String[] args) {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, "Tema"));
        tasks.add(new Task(2, "Antrenament"));
        tasks.add(new Task(3, "Banca"));
        tasks.add(new Task(4, "Cumparaturi"));
        tasks.add(new Task(5, "Lectii"));
        tasks.get(2).markDone();   // Banca
        tasks.get(4).markDone();   // Lectii

        String joined = tasks.stream()
                .map(Task::getTitle)
                .sorted()
                .collect(Collectors.joining(", "));
        System.out.println(joined);

        Map<Boolean, List<Task>> byDone = tasks.stream()
                .collect(Collectors.groupingBy(Task::isDone));
        System.out.println(byDone.get(true).size());
        System.out.println(byDone.get(false).size());

        System.out.println(tasks.stream().anyMatch(Task::isDone));
        System.out.println(tasks.stream().allMatch(Task::isDone));
    }
}
