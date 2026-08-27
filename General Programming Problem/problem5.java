import java.util.Scanner;

public class problem5 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter length: ");
        int a= input.nextInt();
        System.out.println("Enter width: ");
        int b= input.nextInt();
        int area= a*b;
        int parameter= 2*(a+b);

        System.out.println("Area :"+ area);
        System.out.println("Parameter: "+ parameter);
        input.close();
    }
}
