import java.util.Scanner;

public class celsius_to_fahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter temp in celsius: ");
        double celsius= input.nextDouble();
        double farenheit= (celsius*9/5)+32;
        System.out.println("Temp in Farenheit: "+ farenheit);
        input.close();
    }
}
