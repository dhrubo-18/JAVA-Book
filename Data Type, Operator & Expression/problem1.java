import java.util.Scanner;

/**
 * checking 4 inputs are equal or not
 */
public class problem1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter value of a: ");
        int a = input.nextInt();
        System.out.println("Enter value of b: ");
        int b = input.nextInt();
        System.out.println("Enter value of c: ");
        int c = input.nextInt();
        System.out.println("Enter value of d: ");
        int d = input.nextInt();

        boolean compare = (a == b) && (b == c) && (c == d);

        if (compare)
            System.out.println("All are equal");
        else
            System.out.println("Not equal");
        input.close();
    }
}