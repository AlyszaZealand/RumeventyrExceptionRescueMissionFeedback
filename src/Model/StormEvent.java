package Model;

import java.util.Random;

public class StormEvent extends Event {

    private static final Random RANDOM = new Random();
    private Spaceship spaceship = gameState.getSpaceship();

    public StormEvent(GameState gameState, IntReader intReader) {
        super(gameState, intReader);
    }

    @Override
    public String resultMessage(int damage) {
        return "Storm skade : - "+ damage +"\n" +
                "Shield level: " + spaceship.getShieldLevel() + " reducerer skade med " + spaceship.getShieldLevel() +"\n";
//                "Integritet: " + spaceship.getIntegrity() +"\n" +
//                "Brændstof: " + spaceship.getFuel();

                    // SKRIV " -fuel " her, se opdateret fuel i Status.
    }
    @Override
    public String missionMessage() {
        return "EVENT 1 - Rumstorm\n " +
                "En voldsom rumstorm nærmer sig\n" +
                "Vælg Handling:\n" +
                "1) Flyv igennem stormen (høj risiko)\n" +
                "2) Tag en omvej (-10 brændstof, lavere skade)\n";
    }
    @Override
    public String missionMessage(String message){
        return message;
    }

    @Override
    public void play() {
        // ?
        System.out.println(missionMessage());

        int damage;
        int shield = spaceship.getShieldLevel();
        Random random = new Random();

        int choice = intReader.readInt("> ");

        if (choice == 1) {
            if (shield > 0) {
                damage = random.nextInt(50) / spaceship.getShieldLevel();
            } else {
                damage = random.nextInt(50);
            }
            spaceship.takeDamage(damage);

        }  else {
                if (shield > 0) {
                    damage = random.nextInt(20) / spaceship.getShieldLevel();
                } else {
                    damage = random.nextInt(20);
                }
                spaceship.burnFuel(10);

                spaceship.takeDamage(damage);

        }

//        int shield = spaceship.getShieldLevel();
//        int reduced =
//        int finalDamage = damage - reduced;
//
//        spaceship.setIntegrity(spaceship.getIntegrity() - spaceship.takeDamage());

        System.out.println(resultMessage(damage));

        gameState.addLog("Event 1: Storm valgt, rå skade " + damage + ", shield reduceret "+ damage + ", endelig skade " + spaceship.getIntegrity());

    }
}