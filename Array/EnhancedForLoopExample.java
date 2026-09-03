public class EnhancedForLoopExample {
    public static void main(String[] args) {
        int numbers[] = { 4, 5, 98, 47, 25, 1, 4 };
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        System.out.println("Sum = " + sum);
    }
}
