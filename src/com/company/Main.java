package com.company;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static boolean         running        = true;
    public static Scanner         scanner        = new Scanner(System.in);
    public static List<t_Auto>    myWashList     = Collections.synchronizedList(new ArrayList<>());
    public static t_Warteschlange myWarteschlange = new t_Warteschlange(myWashList);

    public static void main(String[] args) {
        printWelcome();

        while (running) {
            switch (printMenu()) {
                case 1: add();                                          break;
                case 2: delete();                                       break;
                case 3: alleAnzeigen();                                 break;
                case 4: startWaschen();                                 break;
                case 5: stopWaschen();                                  break;
                case 6: printGoodbye(); running = false;                break;
                default:
                    System.out.println("Bitte geben Sie eine gültige Nummer (1–6) ein.");
                    System.out.println();
                    break;
            }
        }
    }

    public static void printWelcome() {
        System.out.println("========================================");
        System.out.println("   Willkommen bei der Autowaschanlage!  ");
        System.out.println("========================================\n");
    }

    public static void printGoodbye() {
        System.out.println("\nVielen Dank, dass Sie die Autowaschanlage genutzt haben.");
        System.out.println("Bis zum nächsten Mal!");
    }

    public static int printMenu() {
        int option = 0;

        System.out.print("""

            (1) Neues Auto hinzufügen
            (2) Auto löschen
            (3) Alle Autos anzeigen
            (4) Waschvorgang starten
            (5) Waschvorgang stoppen
            (6) Programm beenden
            Wählen Sie eine Option (1–6): """);

        try {
            String line = scanner.nextLine().trim();
            option = Integer.parseInt(line);

            if (option < 1 || option > 6) {
                throw new IllegalArgumentException("Die Zahl muss zwischen 1 und 6 liegen.");
            }
        } catch (NumberFormatException e) {
            System.out.println("\nFehler: Bitte geben Sie eine gültige Zahl ein.");
        } catch (IllegalArgumentException e) {
            System.out.println("Fehler: " + e.getMessage());
        }

        return option;
    }

    public static void add() {
        t_Auto car = new t_Auto();
        boolean valid = false;

        System.out.println("\n=== Neues Auto hinzufügen ===");


        while (!valid) {
            System.out.print("Farbe des Autos     : ");
            try {
                car.setCarColor(validateInput(scanner.nextLine()));
                valid = true;
            } catch (InvalidInputException e) {
                System.out.println("Ungültige Eingabe: Nur Buchstaben erlaubt!");
            }
        }


        valid = false;
        while (!valid) {
            System.out.print("Typ des Autos       : ");
            try {
                car.setCarType(validateInput(scanner.nextLine()));
                valid = true;
            } catch (InvalidInputException e) {
                System.out.println("Ungültige Eingabe: Nur Buchstaben erlaubt!");
            }
        }


        System.out.print("Kennzeichen         : ");
        car.setCarLicenses(scanner.nextLine().trim().toUpperCase());

        myWashList.add(car);
        System.out.println("\n=== Auto erfolgreich gespeichert! ===");
    }

    public static void delete() {
        if (myWashList.isEmpty()) {
            System.out.println("\nKeine Autos gespeichert – nichts zu löschen.");
            return;
        }

        System.out.println("\n=== Auto löschen ===");
        printListe();

        int choice = 0;
        boolean valid = false;

        while (!valid) {
            System.out.printf("Welches Auto möchten Sie löschen? (1–%d, 0 = Abbrechen): ", myWashList.size());
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());

                if (choice == 0) {
                    System.out.println("Löschen abgebrochen.");
                    return;
                }
                if (choice < 1 || choice > myWashList.size()) {
                    System.out.printf("Fehler: Bitte eine Zahl zwischen 1 und %d eingeben.%n", myWashList.size());
                } else {
                    valid = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Fehler: Bitte eine gültige Zahl eingeben!");
            }
        }

        t_Auto toDelete = myWashList.get(choice - 1);
        System.out.printf("Wirklich löschen – %s %s (Kennzeichen: %s)? (j/n): ",
                toDelete.getCarColor(), toDelete.getCarType(), toDelete.getCarLicenses());

        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("j")) {
            myWashList.remove(choice - 1);
            System.out.printf("%nAuto \"%s %s\" wurde gelöscht.%n",
                    toDelete.getCarColor(), toDelete.getCarType());
            System.out.printf("Noch %d Auto(s) in der Warteschlange.%n%n", myWashList.size());
        } else {
            System.out.println("Löschen abgebrochen.");
        }
    }

    public static void alleAnzeigen() {
        if (myWashList.isEmpty()) {
            System.out.println("\n=== Keine Autos in der Warteschlange! ===");
            return;
        }
        System.out.printf("%n=== Warteschlange: %d Auto(s) ===%n", myWashList.size());
        for (t_Auto car : myWashList) {
            car.printAuto();
        }
    }

    public static void startWaschen() {
        if (myWashList.isEmpty()) {
            System.out.println("\nKeine Autos in der Warteschlange.");
            return;
        }

        if (myWarteschlange.isAlive()) {
            System.out.println("\nDer Waschvorgang läuft bereits.");
            return;
        }

        if (myWarteschlange.getState() == Thread.State.TERMINATED) {
            myWarteschlange = new t_Warteschlange(myWashList);
        }
        myWarteschlange.start();
        System.out.println("\nWaschvorgang gestartet!");
    }

    public static void stopWaschen() {
        if (!myWarteschlange.isAlive()) {
            System.out.println("\nKein aktiver Waschvorgang zum Stoppen.");
            return;
        }
        myWarteschlange.interrupt();
        System.out.println("\nWaschvorgang wird gestoppt...");
    }

    private static void printListe() {
        System.out.println("─".repeat(60));
        for (int i = 0; i < myWashList.size(); i++) {
            System.out.printf("  [%d] %s%n", i + 1, myWashList.get(i));
        }
        System.out.println("─".repeat(60));
    }

    public static String validateInput(String input) throws InvalidInputException {
        if (input == null || input.isBlank() || !input.matches("^[a-zA-ZäöüÄÖÜß]+$")) {
            throw new InvalidInputException("Eingabe enthält ungültige Zeichen!");
        }
        return input;
    }
}