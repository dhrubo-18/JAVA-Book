import java.util.Scanner;
public class odd_or_even {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a= input.nextInt();
        if(a%2==0)
        {
            System.out.println(a +"Even Number");
        }
        else 
            System.out.println(a+ "Odd Number");
        input.close();

    }
}
