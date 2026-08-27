import java.util.Scanner;

public class problem12 {
    public static void main(String[] args) {
        Scanner input = new Scanner( System.in);

        System.out.println("Enter character: ");
        char x = input.next().charAt(0);

        if(Character.isDigit(x))
            System.out.println(x +" is a digit");
        else if(Character.isLetter(x))
            System.out.println(x+ " is a letter");
        else
            System.out.println(x + " is a special character");
        input.close();
    }
}
