import java.util.Scanner;

public class AverageMinAndMaxCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Length of array: ");
        int sizeofArray = input.nextInt();

        int myArray[] = new int[sizeofArray];

        for (int i = 0; i < myArray.length; i++) {
            System.out.print(i + ": ");
            myArray[i] = input.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < myArray.length; i++) {
            sum += myArray[i];
        }
        double average = (double) sum / myArray.length;

        int max = myArray[0];
        int min = myArray[0];

        for (int i = 1; i < myArray.length; i++) {
            if (min > myArray[i])
                min = myArray[i];
            if (max < myArray[i])
                max = myArray[i];
        }
        input.close();

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
        System.out.println("Max = " + max);
        System.out.println("Min = " + min);

    }
}
