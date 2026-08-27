import java.util.Scanner;

public class leap_year {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter a year: ");
        int a= input.nextInt();

        boolean divisibleby4= a%4==0;
        boolean divisibleby100= a%100==0;
        boolean divisibleby400= a%400==0;

        boolean leapyear=(divisibleby4 && !divisibleby100) || divisibleby400;

        if(leapyear)
            System.out.println(a +" "+ "is leap year");
        else
            System.out.println(a +" "+ "is not a leap year");
        input.close();
    }
}
