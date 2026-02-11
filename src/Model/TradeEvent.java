package Model;

public class TradeEvent extends Event {

    public static final int SHIELD_COST = 4;
    public static final int FUEL_PER_PART = 5;

    public TradeEvent(GameState gameState, IntReader intReader) {
        super(gameState, intReader);
    }

    @Override
    public String resultMessage(int damage) {
        return " ";
    }

    @Override
    public String missionMessage() {
        return "EVENT 2 - HANDEL OG SHIELD\n" +
                "Et rumvæsen tilbyder handel og opgraderinger\n"+
                "Vælg handling:\n" +
                "1) Byt reservedele for brændstof\n" +
                "2) Køb shield level 1 (koster " + SHIELD_COST + " reservedele\n" +
                "3) Spring over";
    }
    public String missionMessage(String message){
        return message;
    }

    @Override
    public void play() {
        Spaceship spaceship = gameState.getSpaceship();

        System.out.println(missionMessage());

        int choice = intReader.readInt("> ");

        switch (choice) {
            case 1:
                handleTrade(spaceship);
                break;
            case 2:
                handleShieldPurchase(spaceship);
                break;
            case 3:
                missionMessage("Springer over handel/shield");
                gameState.addLog("Event 2: Springede over handel/shield");
                break;
            default:
                missionMessage("Ugyldigt valg - ingen handling udført");
                gameState.addLog("Event 2: ugyldigt valg");
        }

    }

    private void handleTrade(Spaceship spaceship) {


    }

    private void handleShieldPurchase(Spaceship spaceship) {


    }

}
