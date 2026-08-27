public class DoublePalindromeCheck {
    public static void main(String[] args) {
        // Step 1: Define the two numbers you want to check
        int num1 = 121;
        int num2 = 456;

        // Step 2: Array to loop through both numbers sequentially
        int[] numbers = {num1, num2};

        // Step 3: Use an enhanced for loop to process each number
        for (int originalNum : numbers) {
            int reversedNum = 0;

            // Step 4: Standard for loop to reverse the digits mathmatically
            for (int temp = originalNum; temp != 0; temp /= 10) {
                int remainder = temp % 10;
                reversedNum = (reversedNum * 10) + remainder;
            }

            // Step 5: Check and print results
            if (originalNum == reversedNum) {
                System.out.println(originalNum + " is a palindrome.");
            } else {
                System.out.println(originalNum + " is NOT a palindrome.");
            }
        }
    }
}
