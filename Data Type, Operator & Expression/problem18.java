import java.util.Scanner;

public class problem18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter total slices: ");
        int x = input.nextInt();

        System.out.println("Enter number of your friends: ");
        int friends = input.nextInt();

        System.out.println("How many slices each wants: ");
        int want = input.nextInt();

        int total = friends * want;

        if (x >= total)
            System.out.println("Yes, it's possible to split the pizza fairly.");
        else
            System.out.println("Sorry, it's not possible to split the pizza fairly.");
        input.close();
    }
}
