import java.util.Scanner;

public class Input04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(Input04.class.getResourceAsStream("input04text.txt"));

        // Skip the first three lines to reach the line with BlueBumper.
        sc.nextLine();
        sc.nextLine();
        sc.nextLine();

        System.out.println(sc.findInLine("BlueBumper"));
        int xPosition = sc.nextInt();
        int yPosition = sc.nextInt();
        System.out.println("X: " + xPosition + ", Y: " + yPosition);
        sc.close();
    }
}
