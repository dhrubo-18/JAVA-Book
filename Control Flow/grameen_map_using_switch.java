import java.util.Scanner;

public class grameen_map_using_switch {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.println("""
                0. Download MyGp
                1. Balance, Call Rate & FnF
                2. GP Start
                3. Internet Pack
                4. Talk Time/=/ Minutes Pack
                5. My Offers
                6. Welcome Tune
                """);

        int number= input.nextInt();
        
        switch (number) {
            case 0:
                System.out.println("Downloading MyGP");
                break;
            case 1:
                System.out.println("You donnot have sufficient balance, recharge now");
                break;
            case 2:
                System.out.println("Your sounding privileged");
                break;
            case 3:
                System.out.println("1 GB at Tk 38 \n"+"5 GB at Tk 299");
                break;
            case 4:
                System.out.println("You have 100 minutes free talktime, use them");
                break;
            case 5:
                System.out.println("You donnot have any offer, migrate to another provider!");
                break;
            case 6:
                System.out.println("We are out of service at this moment");    
                break;
            default:
                System.out.println("You pressed wrong code");
                break;
        }
        input.close();
    }
}
