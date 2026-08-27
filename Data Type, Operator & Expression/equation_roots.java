import java.util.Scanner;

public class equation_roots {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter value a: ");
        int a= input.nextInt();
        System.out.println("Enter value b: ");
        int b= input.nextInt();
        System.out.println("Enter value c: ");
        int c= input.nextInt();

        double determinant= b*b-4*a*c;
        
        if(determinant>0)
        {
            double root1=( -b+ Math.sqrt(determinant))/(2*a);
            double root2=( -b- Math.sqrt(determinant))/(2*a);
            System.out.println("The roots are "+root1 +" and "+ root2);
        }
        else if (determinant==0) {
            double root = -b/(2*a);
            System.out.println("The root is "+ root);
            
        }
        else
        {
            System.out.println("No real roots");
        }
        input.close();
    }
}
