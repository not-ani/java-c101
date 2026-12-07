public class Game {
    private final int id;
    private final int temperature;
    private final String awayTeam;
    private final String homeTeam;
    private final int awayScore;
    private final int homeScore;

    public Game(int id, int temperature, String awayTeam, int awayScore, String homeTeam, int homeScore) {
        this.id = id;
        this.temperature = temperature;
        this.awayTeam = awayTeam;
        this.homeTeam = homeTeam;
        this.awayScore = awayScore;
        this.homeScore = homeScore;
    }

    public int getTemperature() {
        return temperature;
    }

    @Override
    public String toString() {
        return String.format("Game #%d%nTemperature: %d%nAway Team: %s, %d%nHome Team: %s, %d",
                id, temperature, awayTeam, awayScore, homeTeam, homeScore);
    }
}
