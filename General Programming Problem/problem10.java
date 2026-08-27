import java.util.Scanner;
public class problem10 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter radian: ");
        double radian=input.nextDouble();
        double degree= (radian*180)/3.14159;

        System.out.println("degree =" + " "+degree);
        input.close();
        
    }
}
