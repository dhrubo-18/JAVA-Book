import java.util.Scanner;

public class problem1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a= input.nextInt();

        System.out.print("Enter another number: ");
        int b= input.nextInt();

        int add= a+b;
        int subs= a-b;
        int multi=a*b;
        int div=a/b;

        System.out.println("Add: "+ add);
        System.out.println("Subs1: "+ subs);
        System.out.println("Multi: "+ multi);
        System.out.println("Div: "+ div);
        input.close();

    }
}
