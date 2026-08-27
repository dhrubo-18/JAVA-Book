import java.util.Scanner;

public class user_input {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a value: ");
        int a= input.nextInt();
        System.out.println("Enter another Value: ");
        int b=input.nextInt();

        int sum= a+b;
        System.out.println("Sum:"+ sum);
        input.close();
    }
}
