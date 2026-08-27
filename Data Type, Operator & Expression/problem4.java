import java.util.Scanner;

public class problem4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter value of Ax: ");
        int Ax = input.nextInt();
        System.out.println("Enter value of Ay: ");
        int Ay = input.nextInt();
        System.out.println("Enter value of Bx: ");
        int Bx = input.nextInt();
        System.out.println("Enter value of By: ");
        int By = input.nextInt();
        System.out.println("Enter value of Cx: ");
        int Cx = input.nextInt();
        System.out.println("Enter value of Cy: ");
        int Cy = input.nextInt();

        double area = Math.abs(Ax * (By - Cy) + Bx * (Cy - Ay) + Cx * (Ay - By)) / 2;
        System.out.println("The area is " + area);
        input.close();
        

    }
}
