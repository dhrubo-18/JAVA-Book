// import java.util.Arrays;

// public class problem3 {
//     public static void main(String[] args) {
//         int[] array= {2,5,9,5,6,77,14};
//         Arrays.sort(array);

//         System.out.println(Arrays.toString(array));
//     }
// }

//2nd way using array



public class problem3 {
    public static void main(String[] args) {
        int array[] = { 2, 5, 6, 8, 88, 4, 7 };

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] > array[j]) {
                    int temp = array[j];

                    array[j] = array[i];
                    array[i] = temp;
                }

            }
        }

        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i] + " ");
        }
    }
}
