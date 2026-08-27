import java.util.Scanner;

public class Problem6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("How many product did you buy? ");
        int products = input.nextInt();
        int TotalPrice = 0;
        System.out.println("Enter the price one by one: ");
        for (int i = 1; i <= products; i++) {
            int x = input.nextInt();
            // System.out.println(x);
            TotalPrice += x;
        }
        int aftertax = TotalPrice + (TotalPrice * 15) / 100;
        System.out.println("Total price: " + aftertax);
        System.out.println("Please pay the money: ");
        int money = input.nextInt();
        int extraneed = aftertax - money;

        if (money < aftertax) {
            System.out.println("You have to pay more " + extraneed);
        }
        System.out.println("Please pay the money: ");
        int secondmoney = input.nextInt();

        if (secondmoney > extraneed) {
            System.out.println("Here is your change: " + (secondmoney - extraneed));
        }
        input.close();

    }
}
