import java.util.Scanner;

public class problem16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter monthly amount: ");
        int amount = input.nextInt();

        int month = 3500000 / amount;

        int days = month * 30;

        System.out.println("Can by car after " + days + " days");

        input.close();
    }
}
