package org.example.lambdas;

import org.example.tasks.Task;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LambdaDemo {
    public static void main(String[] args) {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(1, "Tema"));
        tasks.add(new Task(2, "Antrenament"));
        tasks.add(new Task(3, "Banca"));
        tasks.add(new Task(4, "Cumparaturi"));
        tasks.get(2).markDone();

        tasks.sort(Comparator.comparing(Task::getTitle));
        tasks.forEach(System.out::println);

        System.out.println("Acum se afiseaza lista dupa eliminarea taskului done");

//        tasks.removeIf(Task::isDone);
//        tasks.forEach(System.out::println);

        System.out.println("-----------------");
        List<String> titles = tasks.stream().map(Task::getTitle).toList();
        System.out.println(titles);

        System.out.println("-----------------");

        long notDone = tasks.stream().filter(t -> !t.isDone()).count();
        System.out.println(notDone);

        System.out.println("-----------------");

        List<String> undoneSorted = tasks.stream().filter(t -> !t.isDone()).map(Task::getTitle).sorted().toList();
        System.out.println(undoneSorted);

        System.out.println(tasks.size());
    }
}
