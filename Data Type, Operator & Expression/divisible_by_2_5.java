import java.util.Scanner;

public class divisible_by_2_5 {
    public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
    
            System.out.println("Enter a number: ");
            int a= input.nextInt();
            boolean divisibleby2= a%2==0;
            boolean divisibleby5=a%5==0;
    
            boolean divisbleby2And5= divisibleby2 && divisibleby5;
    
            if(divisbleby2And5)
                System.out.println("Divisible by both 2 and 5");
            else
                System.out.println("Not divisible by both 2 and 5");
            input.close();
        }
       
}
