package View;

import Model.Spaceship;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private static final Scanner SCANNER = new Scanner(System.in);

    public ConsoleView() {}

    public static void printHeader(String title) {
        System.out.println("\n=== " + title + " ===\n");
    }

    public static void printStatus(Spaceship spaceship) {
        System.out.println("STATUS");
        System.out.println("Brændstof : " + spaceship.getFuel());
        System.out.println("Integritet : " + spaceship.getIntegrity());
        System.out.println("Reservedele : " + spaceship.getSpareParts());
        System.out.println("Shield : " + spaceship.getShieldLevel());
        System.out.println("Repair Kit : " + spaceship.isRepairKitUsed());
    }

    public static void printLog(List<String> log) {
        System.out.println("\nEVENT LOG");
        log.forEach(line -> System.out.println("- " + line));
    }

    public String printMessage(String message){
        return " ";
    }

    public static String prompt(String message) {
        System.out.println(message);
        return SCANNER.nextLine().trim();
    }

}
