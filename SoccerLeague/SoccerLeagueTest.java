import java.util.Scanner;

public class SoccerLeagueTest {
    public static void main(String[] args) {
        Scheduler scheduler = new Scheduler();

        try (Scanner input = new Scanner(System.in)) {
            while (!scheduler.isSeasonOver()) {
                System.out.println("Enter this week's temperature in Fahrenheit:");
                if (!input.hasNextLine()) {
                    System.out.println("Input ended. Showing results so far.");
                    break;
                }

                int temperature;
                try {
                    temperature = Integer.parseInt(input.nextLine().trim());
                } catch (NumberFormatException exception) {
                    System.out.println("Please enter a whole number.");
                    continue;
                }

                if (!scheduler.scheduleWeek(temperature)) {
                    System.out.println("Too cold to play.");
                }
            }
        }

        if (scheduler.isSeasonOver()) {
            System.out.println("Season is over");
        }
        scheduler.printResults();
    }
}
