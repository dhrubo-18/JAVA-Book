import java.util.Scanner;

public class user_input1 {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        System.out.println("Enter radius: ");
        double r= input.nextDouble();
        double area = (r*r*3.1416);
        System.out.println("Area: "+ area);
        input.close();
    }
}
