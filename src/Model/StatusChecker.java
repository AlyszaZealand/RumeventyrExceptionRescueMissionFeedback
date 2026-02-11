package Model;

public class StatusChecker {

    public static void checkCriticalStatus(GameState gs) throws CriticalStatusException {
        Spaceship ss = gs.getSpaceship();
        if (ss.getFuel() < 10) {
            throw new CriticalStatusException("Fuel under 10 - kritisk status");
        }
        if (ss.getIntegrity() < 20) {
            throw new CriticalStatusException("Integrity under 20 - kritisk status");
        }
    }

}
