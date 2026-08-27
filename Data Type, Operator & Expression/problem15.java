import java.util.Scanner;

public class problem15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int x= input.nextInt();

        boolean divisible5= x%5==0;
        boolean divisible6= x%6==0;
        boolean divisible5And6= divisible5 && divisible6;

        if(divisible5And6)
            System.out.println("Divisible by both 5 and 6");
        else
            System.out.println("Not divisible by both 5 and 6");

        input.close();
        
    }
    
}
