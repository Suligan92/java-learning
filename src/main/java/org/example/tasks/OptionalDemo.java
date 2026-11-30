package org.example.tasks;

import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        manager.add("Tema");

        Optional<Task> found = manager.findOptionalById(1);
        Optional<Task> missing = manager.findOptionalById(99);

        System.out.println(found.isPresent()); //true
        System.out.println(missing.isPresent()); //false
        System.out.println(found.get()); //Tema
        System.out.println(missing.map(Task::getTitle).orElse("nu exista")); // nu exista
//        System.out.println(missing.get()); //  NoSuchElementException
    }
}
