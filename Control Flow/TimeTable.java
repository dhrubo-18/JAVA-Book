import java.util.Scanner;

public class TimeTable {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number= input.nextInt();
        int counter= 1;

        while(counter <=10)
        {
            System.out.println(number +" x "+ counter+ " = " + (number*counter));
            counter++;
        
        }
        input.close();
    }
}
