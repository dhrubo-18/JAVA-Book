public class Problem1 {
    public static void main(String[] args) {
        char ch = 'A';
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= i; j++) {

                System.out.print(ch + "  ");
            }
            ch++;
            System.out.println();
        }
    }
}
