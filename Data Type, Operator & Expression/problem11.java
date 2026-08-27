import java.util.Scanner;

public class problem11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of 1st sub: ");
        int a = input.nextInt();
        System.out.println("Enter the number of 2nd sub: ");
        int b = input.nextInt();
        System.out.println("Enter the number of 3rd sub: ");
        int c = input.nextInt();
        System.out.println("Enter the number of 4th sub: ");
        int d = input.nextInt();
        System.out.println("Enter the number of 5th sub: ");
        int e = input.nextInt();
        System.out.println("Enter the number of 6th sub: ");
        int f = input.nextInt();

        int total = a + b + c + d + e + f;

        double average = total / 6.0;

        double percentage = (total * 100)/600;

        System.out.println("Total Number: " + total);
        System.out.println("Average Number: " + average);
        System.out.println("Percentage: " + percentage);

        input.close();

    }
}
