import java.util.Scanner;

public class problem19 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);

        System.out.println("Enter height: ");
        int h= input.nextInt();

        System.out.println("Enter weidth: ");
        int w= input.nextInt();

        System.out.println("Enter radius: ");
        int r= input.nextInt();

        double areaCircle= 3.1416*r*r;
        int areaRectange= h*w;

        boolean fit = areaCircle > areaRectange;

        if(fit)
            System.out.println("The rectangle can fit inside the circle");
        else
            System.out.println("The rectangle cannot fit inside the circle");
        input.close();
    }
}
