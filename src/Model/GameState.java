package Model;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    private final Spaceship spaceship = new Spaceship();
    private final List<String> log = new ArrayList<>();

    public Spaceship getSpaceship() {
        return spaceship;
    }

    public List<String> getLog() {
        return log;
    }

    public void addLog(String entry) {
        log.add(entry);
    }

}
