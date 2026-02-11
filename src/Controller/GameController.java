package Controller;

import Model.*;
import View.ConsoleView;

import java.util.Random;
import java.util.Scanner;

public class GameController {
    private final GameState gameState = new GameState();
    ConsoleView consoleView = new ConsoleView();
    Spaceship spaceship;

    public String resultMessage(String resultMessage) {
        return resultMessage;
    }

//    public void eventStorm() {
//        Scanner scanner = new Scanner(System.in);
//        ConsoleView.printHeader("EVENT 1 - Rumstorm");
//        consoleView.printMessage("En voldsom rumstorm nærmer sig");
//        consoleView.printMessage("Vælg Handling:");
//        consoleView.printMessage("1) Flyv igennem stormen (høj risiko)");
//        consoleView.printMessage("2) Tag en omvej (-10 brændstof, lavere skade)");
//
//        int choice = scanner.nextInt();
//        int damage;
//        int shield = spaceship.getShieldLevel();
//        Random random = new Random();
//        switch (choice) {
//            case 1:
//                if (shield > 0) {
//                    damage = random.nextInt(50) / spaceship.getShieldLevel();
//                } else {
//                    damage = random.nextInt(50);
//                }
//                spaceship.takeDamage(damage);
//                if (spaceship.getIntegrity() > 0) {
//                    resultMessage("Storm skade : -" + damage +
//                            "\nShield level: " + spaceship.getShieldLevel() + " reducerer skade med " + spaceship.getShieldLevel() +
//                            "\nIntegritet: " + spaceship.getIntegrity() +
//                            "\nBrændstof: " + spaceship.getFuel());
//                }
//                break;
//
//            case 2:
//                if (shield > 0) {
//                    damage = random.nextInt(20) / spaceship.getShieldLevel();
//                } else {
//                    damage = random.nextInt(20);
//                }
//                spaceship.burnFuel(10);
//
//                spaceship.takeDamage(damage);
//                if (spaceship.getIntegrity() > 0) {
//                    resultMessage("Storm skade : -" + damage +
//                            "\nShield level: " + spaceship.getShieldLevel() + " reducerer skade med " + spaceship.getShieldLevel() +
//                            "\nIntegritet: " + spaceship.getIntegrity() +
//                            "\nBrændstof: " + spaceship.getFuel());
//                }
//                break;
//        }
//        gameState.addLog("Event 1");
//    }






    private int intReader(String prompt) {
        while (true) {
            try {
                String line = ConsoleView.prompt(prompt);
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("FEJL: Indtast venligst et heltal.");
            }
        }
    }


    public void start() {
        String captain = ConsoleView.prompt("Indtast dit navn: ");
        String shipName = ConsoleView.prompt("Indtast navnet på dit rumskib: ");
        gameState.addLog("Start: Kaptajn " + captain + " på " + shipName);

        ConsoleView.printHeader("START");
        ConsoleView.printStatus(gameState.getSpaceship());

        Event[] events = {
                new StormEvent(gameState, this::intReader),
                new TradeEvent(gameState, this::intReader),
//                new EngineEvent(gameState, this::readInt)
        };

        try {
            for (int i = 0; i < events.length; i++) {
                ConsoleView.printHeader("EVENT" + (i + 1));
                events[i].play();
                StatusChecker.checkCriticalStatus(gameState);
                ConsoleView.printStatus(gameState.getSpaceship());
            }
            System.out.println("\nMISSION FULDFØRT - du overlevede!");
        } catch (CriticalStatusException e) {
            System.out.println("\nGAME OVER: " + e.getMessage());
        } finally {
            ConsoleView.printLog(gameState.getLog());
        }


    }


}
