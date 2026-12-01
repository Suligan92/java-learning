package org.example.tasks;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class TaskApp {
    private static final String FILE_NAME = "tasks.txt";

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> addTask(scanner, manager);
                case "2" -> listTasks(manager);
                case "3" -> markTaskDone(scanner, manager);
                case "4" -> removeTask(scanner, manager);
                case "5" -> listSortedByTitle(manager);
                case "6" -> listUndoneFirst(manager);
                case "7" -> showTaskById(scanner, manager);
                case "8" -> removeDoneTasks(manager);
                case "9" -> saveTasks(manager);
                case "10" -> loadTasks(manager);
                case "11" -> showUndoneCount(manager);
                case "12" -> searchTasks(scanner, manager);
                case "0" -> {
                    System.out.println("La revedere!");
                    return;
                }
                default -> System.out.println("Operatiune necunoscuta.");
            }
        }

    }

    private static void searchTasks(Scanner scanner, TaskManager manager) {
        System.out.println("Text cautat: ");
        String text = scanner.nextLine();
        for (Task t : manager.searchByTitle(text)) {
            System.out.println(t);
        }
    }

    private static void showUndoneCount(TaskManager manager) {
        System.out.println("Nefacute:" + manager.countUndone());
    }

    private static void loadTasks(TaskManager manager) {
        try {
            manager.loadFromFile(Path.of(FILE_NAME));
            System.out.println("Incarcat din "  + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Eroare la incarcare: " + e.getMessage());
        }
    }

    private static void saveTasks(TaskManager manager) {
        try {
            manager.saveToFile(Path.of(FILE_NAME));
            System.out.println("Salvat in " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Eroare la salvare: " + e.getMessage());
        }
    }

    private static void removeDoneTasks(TaskManager manager) {
        int count = manager.removeDone();
        System.out.println("Au fost sterse " + count + " sarcini.");
    }

    private static void showTaskById(Scanner scanner, TaskManager manager) {
        Integer id = readId(scanner);
        if (id != null) {
            try {
                System.out.println(manager.getById(id));
            } catch (TaskNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void listUndoneFirst(TaskManager manager) {
        for (Task t : manager.getAllUndoneFirst()) {
            System.out.println(t);
        }
    }

    private static void listSortedByTitle(TaskManager manager) {
        for (Task t : manager.getAllSortedByTitle()) {
            System.out.println(t);
        }
    }

    private static void removeTask(Scanner scanner, TaskManager manager) {
        Integer id = readId(scanner);
        if (id != null) {
            if (manager.remove(id)) {
                System.out.println("Sarcina eliminata.");
            } else {
                System.out.println("Nu exista sarcina cu acest id");
            }
        }
    }

    private static void markTaskDone(Scanner scanner, TaskManager manager) {
        Integer id = readId(scanner);
        if (id != null) {
            if (manager.markDone(id)) {
                System.out.println("Sarcina marcata.");
            } else {
                System.out.println("Nu exista sarcina cu acest id");
            }
        }
    }

    private static void listTasks(TaskManager manager) {
        for (Task t : manager.getAll()) {
            System.out.println(t);
        }
        System.out.println("Astea sunt toate sarcinile existente la moment.");
    }

    private static void addTask(Scanner scanner, TaskManager manager) {
        System.out.println("Titlu: ");
        String title = scanner.nextLine();
        manager.add(title);
        System.out.println("Sarcina adaugata.");
    }

    private static void printMenu() {
        System.out.println("1. Adauga sarcina");
        System.out.println("2. Listeaza sarcinile");
        System.out.println("3. Marcheaza ca terminata");
        System.out.println("4. Sterge sarcina");
        System.out.println("5. Listeaza sortat dupa titlu");
        System.out.println("6. Listeaza nefacutele primele");
        System.out.println("7. Afiseaza o sarcina dupa id");
        System.out.println("8. Sterge sarcinile terminate");
        System.out.println("9. Salveaza in fisier");
        System.out.println("10. Incarca din fisier");
        System.out.println("11. Numar nefacute");
        System.out.println("12. Cauta dupa titlu");
        System.out.println("0. Iesire");
        System.out.println("Alege: ");
    }

    private static Integer readId(Scanner scanner) {
        System.out.println("Id: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Id invalid. Id-ul trebuie sa fie un numar!");
            return null;
        }
    }
}
