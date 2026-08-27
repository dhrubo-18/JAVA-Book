import java.util.Scanner;

public class letter_grade_checking {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter score: ");
        int n = input.nextInt();

        if (n >= 80) {
            System.out.println("A+");
        } else {
            if (n >= 70) {
                System.out.println("A");
            } else {
                if (n >= 60) {
                    System.out.println("A-");
                } else {
                    if (n >= 50) {
                        System.out.println("B");
                    } else {
                        if (n >= 40) {
                            System.out.println("C");
                        } else {
                            if (n >= 33) {
                                System.out.println("D");
                            } else
                                System.out.println("F");
                        }
                    }
                }
            }
        }
        input.close();
    }

}
