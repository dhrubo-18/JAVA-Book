import java.util.Scanner;
public class problem9 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter hight: ");
        int hight=input.nextInt();
        System.out.println("Enter width: ");
        int width=input.nextInt();
        System.out.println("Enter depth: ");
        int depth= input.nextInt();

        int volume= hight*width*depth;
        System.out.println("Volume ="+" "+volume);
        input.close();
    }
}
