package org.example;

import java.util.Scanner;

public class App{
    public static void main(String[] args) {
        runCalculator();
    }

    public static void runCalculator() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Calculator ===");

        System.out.print("Erste Zahl: ");
        int zahl1 = scanner.nextInt();

        System.out.print("Zweite Zahl: ");
        int zahl2 = scanner.nextInt();

        System.out.println("\nWähle Operation:");
        System.out.println("1. Plus   (+)");
        System.out.println("2. Minus  (-)");
        System.out.println("3. Multip (*)");
        System.out.println("4. Divide (/)");
        int wahl = scanner.nextInt();

        double ergebnis = 0;

        switch (wahl) {
            case 1:
                ergebnis = Calculator.add(zahl1, zahl2);
                System.out.println(zahl1 +" + "+ zahl2 + " = " + ergebnis);
                break;
            case 2:
                ergebnis = Calculator.subtract(zahl1, zahl2);
                System.out.println(zahl1 +" - "+ zahl2 + " = " + ergebnis);
                break;
            case 3:
                ergebnis = Calculator.multiply(zahl1, zahl2);
                System.out.println(zahl1 +" * "+ zahl2 + " = " + ergebnis);
                break;
            case 4:
                ergebnis = Calculator.divide(zahl1, zahl2);
                System.out.println(zahl1 +" / "+ zahl2 + " = " + ergebnis);
                break;
            default:
                System.out.println("Ungültige Wahl");
        }
        scanner.close();
    }
}
