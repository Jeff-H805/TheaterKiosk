import java.util.Scanner;

public class TheaterKiosk {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int age;

        System.out.print("Enter your age: ");
        if (in.hasNextInt()) {
            age = in.nextInt();
            in.nextLine(); // Clear buffer

            if (age >= 21) {
                System.out.println("You get a paper wrist band.");
            }
            // If under 21, do nothing
        } else {
            String trash = in.nextLine();
            System.out.println("Invalid input: " + trash);
            System.out.println("Please enter a valid age.");
        }

        in.close();
    }
}
