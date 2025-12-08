package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class TodoApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> aufgabenListe = new ArrayList<>();
        boolean running = true;

        while (running) {
            System.out.println("=== Todo App ===");
            System.out.println("1. Task hinzufügen");
            System.out.println("2. Alle Tasks anzeigen");
            System.out.println("3. Task erledigen");
            System.out.println("4. Beenden");
            System.out.println("Auswahl: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:

                    System.out.println("Beschreibung: ");
                    String text = scanner.nextLine();
                    aufgabenListe.add(new Task(text));
                    System.out.println("Task gespeichert");
                    break;
                case 2:
                    System.out.println("--- Deine Tasks ---");
                    for (int i = 0; i < aufgabenListe.size(); i++) {
                        Task t = aufgabenListe.get(i);
                        System.out.println((i+1) + ". [" + (t.isDone ? "X" : " ") + "] " + t.description);
                    }
                    break;
                case 3:
                    System.out.println("Welche Nummer erledigen? ");
                    int nr = scanner.nextInt();
                    int index = nr -1;

                    if (index >= 0 && index < aufgabenListe.size()) {
                        aufgabenListe.get(index).markAsDone();
                        System.out.println("Super! Task erledigt.");
                    } else {
                        System.out.println("Ungültige Nummer!");
                    }
                    break;
                case 4:
                    running = false;
                    System.out.println("Bye bye!");
                    break;
            }
        }
        scanner.close();
    }
}


