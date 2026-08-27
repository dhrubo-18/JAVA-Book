import java.util.Scanner;

public class expression {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter value of x: ");
        int x=input.nextInt();
        System.out.println("Enter value of y: ");
        int y=input.nextInt();
        System.out.println("Enter value of a: ");
        int a=input.nextInt();
        System.out.println("Enter value of b: ");
        int b=input.nextInt();

        double result= (x-5)/2+ 2*((55-y)/(double)a -(b+9)/(double)b)/2.5 + 42;
        System.out.println("Result: "+result);

        input.close();

      
    }
}
