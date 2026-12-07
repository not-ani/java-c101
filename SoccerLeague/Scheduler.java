import java.util.ArrayList;
import java.util.Random;

public class Scheduler {
    private static final int FREEZING = 32;
    private static final int WINTER_WEEKS = 3;

    private final Team[] teams = {
        new Team("Team 1"), new Team("Team 2"), new Team("Team 3"), new Team("Team 4")
    };
    private final ArrayList<Game> games = new ArrayList<>();
    private final Random random = new Random();
    private int freezingWeeks;

    public boolean isSeasonOver() {
        return freezingWeeks >= WINTER_WEEKS;
    }

    public boolean scheduleWeek(int temperature) {
        if (isSeasonOver()) {
            return false;
        }
        if (temperature <= FREEZING) {
            freezingWeeks++;
            return false;
        }

        freezingWeeks = 0;
        Team[] lineup = teams.clone();
        for (int i = lineup.length - 1; i > 0; i--) {
            int other = random.nextInt(i + 1);
            Team team = lineup[i];
            lineup[i] = lineup[other];
            lineup[other] = team;
        }

        // Add one possible goal for every 12 degrees above the first playable temperature.
        int maxGoals = Math.min(12, 4 + (temperature - (FREEZING + 1)) / 12);
        for (int i = 0; i < lineup.length; i += 2) {
            playGame(lineup[i], lineup[i + 1], temperature, maxGoals);
        }
        return true;
    }

    private void playGame(Team away, Team home, int temperature, int maxGoals) {
        int awayScore = random.nextInt(maxGoals + 1);
        int homeScore = random.nextInt(maxGoals + 1);

        games.add(new Game(games.size() + 1, temperature, away.getName(), awayScore, home.getName(), homeScore));
        away.recordResult(awayScore, homeScore);
        home.recordResult(homeScore, awayScore);
    }

    public void printResults() {
        System.out.println("\n*********RESULTS*********");
        for (Team team : teams) {
            System.out.println();
            System.out.println(team);
        }

        if (games.isEmpty()) {
            System.out.println("\nNo games were played.");
            System.out.println("Hottest Temp: N/A");
            System.out.println("Average Temp: N/A");
            return;
        }

        int hottest = games.get(0).getTemperature();
        long total = 0;
        for (Game game : games) {
            System.out.println();
            System.out.println(game);
            int temperature = game.getTemperature();
            hottest = Math.max(hottest, temperature);
            total += temperature;
        }

        System.out.println("\nHottest Temp: " + hottest);
        System.out.println("Average Temp: " + (double) total / games.size());
    }
}
