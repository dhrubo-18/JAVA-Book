import java.util.Scanner;

public class problem17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter seconds: ");
        int second = input.nextInt();

        int hours = second / 3600;

        int minutes = (second % 3600) / 60;
        int seconds = second % 60;

        System.out.println("Second: " + seconds);
        System.out.println("Minutes: " + minutes);
        System.out.println("Hours: " + hours);

        input.close();
    }
}
