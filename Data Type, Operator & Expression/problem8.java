import java.util.Scanner;

public class problem8 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);

        System.out.println("Enter a number between 0 and 1000: ");
        int a= input.nextInt();
        int count=0;

       while(a>0)
       {
        int lastDigit= a%10;
        count += lastDigit;
        a= a/10;

       }
       System.out.println(count);
       input.close();
        

    }
}
