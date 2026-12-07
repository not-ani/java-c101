# Soccer league

This Java program simulates a season for four soccer teams. You enter the temperature for each week, and the program keeps track of the games and each team's results.

## How it works

On a week above 32°F, the scheduler shuffles the four teams and pairs them into two games. Every team plays once. Each team gets a random score from zero to the week's goal limit. The limit starts at 4 goals at 33°F and rises by one for every 12°F above that, up to 12 goals.

At 32°F or colder, the teams skip the week. Three freezing weeks in a row end the season. A warmer week resets the count. If you enter something other than a whole number, the program asks again for the same week.

- `Team` keeps the team's name, wins, losses, ties, goals scored, and goals allowed.
- `Game` keeps the game number, temperature, home and away team names, and scores.
- `Scheduler` keeps the four teams in an array and adds each game to an `ArrayList` as the season goes on.
- `SoccerLeagueTest` starts the program and reads each week's temperature.

At the end, the program prints each team's totals and every game's score. It also prints the hottest and average temperatures for the weeks with games. If no teams played, both temperatures show `N/A`.

## Run the program

With a Java Development Kit installed, run these commands from the `SoccerLeague` folder.

```sh
javac *.java
java SoccerLeagueTest
```

Enter `90`, `35`, `32`, `31`, and `30`, one number per line, to try a short season. The program plays four games and reports a hottest temperature of 90°F and an average of 62.5°F. The matchups and scores can change each time you run it.
