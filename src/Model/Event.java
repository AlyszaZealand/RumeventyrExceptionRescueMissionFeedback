package Model;

public abstract class Event {
    protected final GameState gameState;
    protected final IntReader intReader;

    public interface IntReader {
        int readInt(String prompt);
    }

    protected Event(GameState gameState, IntReader intReader) {
        this.gameState = gameState;
        this.intReader = intReader;
    }

    public abstract String missionMessage();
    public abstract String missionMessage(String prompt);
    public abstract String resultMessage(int damage);
    public abstract void play(   );

}
