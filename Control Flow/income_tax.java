import java.util.Scanner;

public class income_tax {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your yearly income: ");
        double income = input.nextDouble();

        double taxableIncome = income - 300000;
        double tax;

        if (taxableIncome <= 100000) {
            tax = (taxableIncome * 0.05);
        } else if (taxableIncome <= (100000 + 300000)) {
            tax = (100000 * 0.05) + (taxableIncome - 100000) * 0.10;
        } else if (taxableIncome <= (100000 + 300000 + 400000)) {
            tax = (100000 * 0.05) + (300000 * 0.10) + (taxableIncome - (100000 + 300000)) * 0.15;
        } else if (taxableIncome <= (100000 + 300000 + 400000 + 500000)) {
            tax = (100000 * 0.05) + (300000 * 0.10) + (300000 * 0.15)
                    + (taxableIncome - (100000 + 300000 + 400000)) * .20;
        } else
            tax = (100000 * 0.05) + (300000 * 0.10) + (300000 * 0.15) + (500000 * 0.20)
                    + (taxableIncome - (100000 + 300000 + 400000 + 500000)) * .25;

        System.out.println("Your tax is: " + tax);
        input.close();

    }
}
