import java.util.Scanner;

public class problem5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the size: ");
        int sizeofArray = input.nextInt();

        int[] myArray = new int[sizeofArray];

        for (int i = 0; i < myArray.length; i++) {
            System.out.print(i+ ": ");
            myArray[i] = input.nextInt();
        }
        int max = myArray[0];
        int min = myArray[0];

        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] > max)
                max = myArray[i];
            if (myArray[i] < min)
                min = myArray[i];
        }

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        input.close();
    }
}
