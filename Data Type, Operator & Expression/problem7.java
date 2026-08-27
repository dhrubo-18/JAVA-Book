
/* checking triangle */
import java.util.Scanner;

public class problem7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter first edge: ");
        int a= input.nextInt();

        System.out.println("Enter second edge: ");
        int b= input.nextInt();

        System.out.println("Enter third edge: ");
        int c= input.nextInt();

        boolean triangle= (a+b) > c;
        if(triangle)
            System.out.println("Inputs are valid");
        else
            System.out.println("Inputs are invalid");

        input.close();
    }
}
