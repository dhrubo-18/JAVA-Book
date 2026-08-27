/* average of 5 inputs */

import java.util.Scanner;

public class problem2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter value of a: ");
        int a=input.nextInt();
        System.out.println("Enter value of b: ");
        int b=input.nextInt();
        System.out.println("Enter value of c: ");
        int c=input.nextInt();
        System.out.println("Enter value of d: ");
        int d=input.nextInt();
        System.out.println("Enter value of e: ");
        int e=input.nextInt();

        double average = (a+b+c+d+e)/5;
        System.out.println(average);

        input.close();
    }
}
