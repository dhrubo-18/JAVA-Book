import java.util.Scanner;

public class ArrayExample3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Length of array: ");
        int n = input.nextInt();

        int[] myArray = new int[n];

        for (int i = 0; i < myArray.length; i++) {
            System.out.print(i + ": ");
            myArray[i] = input.nextInt();

        }
        System.out.println("Intex\tValue");
        for (int i = 0; i < myArray.length; i++) {
            System.out.println(i + "\t" + myArray[i]);
        }
        input.close();
    }
}
