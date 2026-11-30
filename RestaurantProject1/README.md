# Restaurant project

My program reads 62 restaurants from a file and prints one at random.

## What I added and why

1. I put `restaurants.txt` in the `src` folder so the program has a list to read. In `Main.java`, `loadRestaurants` opens it with `File` and reads one line at a time with `Scanner`. The method splits each line at the commas, trims the spaces, and converts the four numbers to `double` so it can keep decimals. The comma at the end doesn't add a value.
2. I use one `Restaurant` object for each line so the name, four numbers, and hours stay together. The file doesn't say what the numbers mean, so I named the fields `value1` through `value4` and kept them in the same order as the file. The fields are private, with getters and setters to read or change them. `toString()` puts each value on its own labeled line.
3. I make an `ArrayList<Restaurant>` in `main` and pass it to `loadRestaurants`. The method adds each restaurant to the list so it can be picked later.
4. I make a `Random` in `main` and pass it to `printRandomRestaurant`. That method checks for an empty list before picking an index and printing the restaurant at that spot.
5. I put the loading and printing in separate methods so I can see what happens in `main` without reading all the file and printing code at once.

## How to run it

Run these commands from the `RestaurantProject1` folder so Java can find `src/restaurants.txt`.

```sh
javac Main.java Restaurant.java
java Main
```

Each run prints one restaurant with its name, four numbers, and hours.
