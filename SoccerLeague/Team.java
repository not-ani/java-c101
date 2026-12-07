public class Team {
    private final String name;
    private int wins;
    private int losses;
    private int ties;
    private int goalsScored;
    private int goalsAllowed;

    public Team(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void recordResult(int scored, int allowed) {
        goalsScored += scored;
        goalsAllowed += allowed;

        if (scored > allowed) {
            wins++;
        } else if (scored < allowed) {
            losses++;
        } else {
            ties++;
        }
    }

    @Override
    public String toString() {
        return String.format("%s%nWins: %d, Losses: %d, Ties: %d%nGoals Scored: %d, Goals Allowed: %d",
                name, wins, losses, ties, goalsScored, goalsAllowed);
    }
}
