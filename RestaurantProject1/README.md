# Restaurant project

The program asks for a restaurant's details, creates a `Restaurant`, saves it in an `ArrayList<Restaurant>`, and prints its information.

## Why each requirement is included

1. The `name` field identifies the restaurant. The constructor accepts the name along with the wait time, rating, price range, and hours open so the object starts with all five values. Every field is private. Getters let other classes read the values, and setters let them change the values through methods.
2. The `toString()` method returns all five fields on separate, labeled lines. This makes printing a `Restaurant` show readable details instead of the default object text.
3. `Main` uses `Scanner` to ask for every field. Each prompt includes an example to show the expected input. Reading each answer as a full line keeps spaces in names and hours. The wait time and rating are converted to integers, so those answers must be whole numbers.
4. After collecting the answers, `Main` passes them to the constructor to create one `Restaurant`. This puts the user's entries together in an object that the program can use.
5. `Main` creates an `ArrayList<Restaurant>` and adds the new object with `add()`. The list stores restaurant objects together and leaves room to add more in a future version. The program prints the saved entry using its `toString()` method.

## Run

From this folder, run `javac Main.java Restaurant.java` and then `java Main`.

For example, enter `Ani's Restaurant`, `30`, `5`, `$55 - $85`, and `Mon-Fri 10am-11pm, Sat-Sun closed` at the five prompts. The program prints those values with labels after `Restaurant saved:`.
