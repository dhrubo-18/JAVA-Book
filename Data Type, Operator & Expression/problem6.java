/* speed in km/h */
import java.util.Scanner;

public class problem6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter distance in meters: ");
        int d = input.nextInt();

        System.out.println("Enter time taken in minutes: ");
        int t = input.nextInt();

        double speed = (d * 60.0) / (t * 1000);

        System.out.println("Speed in km/h is: " + speed);

        input.close();
    }
}
