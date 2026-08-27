import java.util.Scanner;

public class problem6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter radius");
        int r= input.nextInt();
        double area= 2.598*r*r;
    
        System.out.println("Area of hexagon: "+area);
        input.close();
    }
}
