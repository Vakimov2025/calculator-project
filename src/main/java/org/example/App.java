package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        runCalculator();
    }

    public static void runCalculator() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Super Smart Calculator ===");
        System.out.println("Gib Rechnung ein (z.B. '12+6' oder '32*45')");
        System.out.println("Tippe 'exit' zum Beenden");

        while (running) {
            System.out.println("> ");
            String input = scanner.nextLine(); // Ganze Zeile lesen

            // Leerzeichen enttfernen
            input = input.replace(" ", "");

            if (input.equals("exit")) {
                running = false;
                break;
            }

            // Operator finden
            char operator = ' ';

            if (input.contains("+")) operator = '+';
            else if (input.contains("-")) operator = '-';
            else if (input.contains("*")) operator = '*';
            else if (input.contains("/")) operator = '/';

            if (operator == ' ') {
                System.out.println("Kein Operator gefunden");
                continue; // Nächste Runde
            }

            // String zerlegen bei Operator
            // Index von Operator finden
            int opIndex = input.indexOf(operator);

            // Zahl 1 ausschneiden (Von 0 Bis Operator)
            String teil1 = input.substring(0, opIndex);

            // Zahl 2 ausschneiden (nach Operator bis Ende)
            String teil2 = input.substring(opIndex + 1);

            try {
                int zahl1 = Integer.parseInt(teil1);
                int zahl2 = Integer.parseInt(teil2);

                double ergebnis = 0;
                switch (operator) {
                    case '+':
                        ergebnis = Calculator.add(zahl1, zahl2);
                        break;
                    case '-':
                        ergebnis = Calculator.subtract(zahl1, zahl2);
                        break;
                    case '*':
                        ergebnis = Calculator.multiply(zahl1, zahl2);
                        break;
                    case '/':
                        ergebnis = Calculator.divide(zahl1, zahl2);
                        break;
                }
                System.out.println("= " + ergebnis);

            } catch (NumberFormatException e) {
                System.out.println("Das waren keine gültigen Zahlen");
            }
        }
        scanner.close();

    }
}