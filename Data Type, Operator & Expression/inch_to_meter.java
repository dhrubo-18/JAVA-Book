import java.util.Scanner;

public class inch_to_meter {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter in inch: ");
        double a= input.nextDouble();
        double meters= a*0.0254;

        System.out.println("In meters "+ meters);
        input.close();
    }
}
