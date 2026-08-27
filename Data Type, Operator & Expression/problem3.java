
/*Counting BMI */

import java.util.Scanner;

public class problem3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter hight: ");
        double h = input.nextDouble();
        System.out.println("Enter weight: ");
        int w = input.nextInt();

        double bmi = w / (h * h);
        System.out.println("BMI: " + bmi);
        input.close();
    }
}
