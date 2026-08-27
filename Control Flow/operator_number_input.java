import java.util.Scanner;

public class operator_number_input {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Choose an operator: +, -, * or /: ");
        char operator =input.next().charAt(0);

        System.out.println("Enter 1st number: ");
        int number1= input.nextInt();

        System.out.println("Enter 2nd number: ");
        int number2= input.nextInt();

        int result= switch(operator)
        {
            case '+' -> number1+number2;
            case '-' -> number1-number2;
            case '*' -> number1*number2;
            case '/' -> number1/number2;

            default -> {
                System.out.println("Invalid operator!");
                yield 0;
            }
        };
        System.out.println("Result: "+ result);
        input.close(); 
    }
}
