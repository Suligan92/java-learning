# java-learning

Repository pentru exercițiile mele de repetare a limbajului Java.

## Ce face
O aplicație de consolă pentru gestionarea sarcinilor. Poți adăuga, lista,
marca ca terminate, șterge, căuta și sorta sarcini, iar lista se poate salva
într-un fișier text și încărca din el.

## Tehnologii
- Java 25
- Maven
- IntelliJ IDEA

## Cum rulezi proiectul

1. Clonează repository-ul:
   ```
   git clone https://github.com/Suligan92/java-learning.git
   ```
2. Deschide proiectul în IntelliJ IDEA.
3. Rulează clasa `TaskApp` din `src/main/java/org/example/tasks`.
4. Alege opțiunile din meniu tastând numărul și Enter.
5. Alternativ, construiește cu `mvn package` și rulează:
      `java -cp target/java-learning-1.0-SNAPSHOT.jar org.example.tasks.TaskApp`

## Meniu
| Opțiune | Acțiune |
|---|---|
| 1 | Adaugă o sarcină |
| 2 | Listează sarcinile |
| 3 | Marchează ca terminată |
| 4 | Șterge o sarcină |
| 5 | Listează sortat după titlu |
| 6 | Listează nefăcutele primele |
| 7 | Afișează o sarcină după id |
| 8 | Șterge sarcinile terminate |
| 9 | Salvează în fișier (`tasks.txt`) |
| 10 | Încarcă din fișier |
| 11 | Numără sarcinile nefăcute |
| 12 | Caută după titlu |
| 0 | Ieșire |

## Concepte folosite
- **OOP:** clasele `Task`, `TaskManager`, `TaskApp`; încapsulare; moștenire și clase abstracte (în exercițiile `shapes` și `inheritance`); `equals`/`hashCode`
- **Colecții:** `ArrayList` în `TaskManager`, `List.copyOf` pentru liste imutabile, sortare cu `Comparator` (`comparing`, `thenComparing`); în exerciții: `Map`, `HashMap`, `HashSet`, `Iterator`, `Comparable`
- **Excepții:** clasa proprie `TaskNotFoundException` (unchecked); `try/catch` pentru `NumberFormatException` (în `readId`) și `IOException` (la salvare și încărcare)
- **Generics și lambda/stream:** clasa generică `Box<T>` și metoda generică `firstOrNull`; lambda, referințe la metode (`Task::isDone`), `filter`, `map`, `count`, `sorted`, `Collectors.groupingBy`, `anyMatch`, `allMatch`
- **Optional:** `findOptionalById` cu `findFirst()`, `orElseThrow` în `getById`, `map`/`orElse` în `markDone`
- **Fișiere:** `Files.write`, `Files.readAllLines`, `Path`; format text `id;terminata;titlu`

## Plan de studiu

Java solid → SQL → bazele web → Spring Core → Spring Boot REST → Spring Data JPA → testare → Spring Security → Docker.