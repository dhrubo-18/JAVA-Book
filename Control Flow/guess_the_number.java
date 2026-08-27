import java.util.Scanner;

public class guess_the_number {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Guess a number: ");
        int guess= input.nextInt();

        int number= 15;

        if(guess== number)
        {
            System.out.println("Congratulations! You guessed the number correctly.");
        }
        else if(number > guess)
        {
            System.out.println("The number is greater than "+ guess);
        }
        else
            System.out.println("The number is less than "+ guess);
        input.close();
    }
}
