/* Exchange money */
import java.util.Scanner;

public class problem9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter amount in BDT: ");
        int taka = input.nextInt();

        System.out.println("Enter exchange rate (in USD): ");
        double usd = input.nextDouble();

        System.out.println("Enter exchange rate (in CAD): ");
        double cad = input.nextDouble();

        double USD = taka * usd;
        double CAD = taka * cad;

        System.out.println("USD: " + USD);
        System.out.println("CAD: " + CAD);

        input.close();
    }
}
