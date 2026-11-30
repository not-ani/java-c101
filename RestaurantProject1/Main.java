import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Restaurant> restaurants = new ArrayList<>();
        Random random = new Random();
        File file = new File("src/restaurants.txt");

        try {
            loadRestaurants(file, restaurants);
            printRandomRestaurant(restaurants, random);
        } catch (FileNotFoundException exception) {
            System.err.println("Could not open " + file.getPath() + ". Run from the project folder.");
        }
    }

    private static void loadRestaurants(File file, ArrayList<Restaurant> restaurants)
            throws FileNotFoundException {
        try (Scanner scanner = new Scanner(file, "UTF-8")) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.isBlank()) {
                    continue;
                }

                String[] fields = line.split(",");
                Restaurant restaurant = new Restaurant(
                        fields[0].trim(),
                        Double.parseDouble(fields[1].trim()),
                        Double.parseDouble(fields[2].trim()),
                        Double.parseDouble(fields[3].trim()),
                        Double.parseDouble(fields[4].trim()),
                        fields[5].trim());
                restaurants.add(restaurant);
            }
        }
    }

    private static void printRandomRestaurant(ArrayList<Restaurant> restaurants, Random random) {
        if (restaurants.isEmpty()) {
            System.out.println("No restaurants to choose from.");
            return;
        }

        System.out.println(restaurants.get(random.nextInt(restaurants.size())));
    }
}
