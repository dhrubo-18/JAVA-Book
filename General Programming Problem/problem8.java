import java.util.Scanner;
public class problem8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of wins: ");
        int win=input.nextInt();
        System.out.println("Enter number of draws: ");
        int draw= input.nextInt();
        System.out.println("Enter number of losses: ");
        int lose= input.nextInt();

        int total_points= (win*3)+(draw*1)+(lose*0);
        System.out.println("Total Points ="+" "+total_points);
        input.close();


    }
}
