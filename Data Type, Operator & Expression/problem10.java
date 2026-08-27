/* Charge amount */
import java.util.Scanner;

public class problem10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your amount: ");
        int amount = input.nextInt();

        double charge= amount*0.0185;

        System.out.println("Charge = "+ charge);
        input.close();
    }
}
