import java.util.Scanner;

public class problem7 {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter X1");
        int x1= input.nextInt();
        System.out.println("Enter X2");
        int x2= input.nextInt();
        System.out.println("Enter Y1");
        int y1= input.nextInt();
        System.out.println("Enter Y2");
        int y2= input.nextInt();

        int first= (x1-x2)*(x1-x2);
        int second=(y1-y2)*(y1-y2);

        double result=Math.sqrt(first*second);
        System.out.println("Distance: "+result);
        input.close();
        

    }
}
