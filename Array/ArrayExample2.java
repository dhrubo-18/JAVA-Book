public class ArrayExample2 {
    public static void main(String[] args) {
        int[] myArray = { 45, 5, 53, 8, 6, 8, 1, 0, 56 };
        System.out.println("Index \tValue");

        for (int i = 0; i < myArray.length; i++) {
            System.out.println(i + "\t" + myArray[i]);
        }
    }
}
