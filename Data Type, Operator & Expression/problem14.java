import java.util.Scanner;

public class problem14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter total call duration in minutes: ");
        int number = input.nextInt();

        if (number <= 500)
            System.out.println("Total Bill: 125");
        else if (number > 500 && number <= 1000) {
            int after500 = number - 500;
            double bill500 = after500 * 0.25;
            System.out.println("Total Bill: " + (bill500 + 125));
        } else if (number > 1000) {
            int after1000 = number - 1000;
            int normal = 125;
            double after500 = 500 * 0.25;
            System.out.println("Total Bill: " + (normal + after500 + after1000 * 0.49));
        }
        input.close();
    }
}
