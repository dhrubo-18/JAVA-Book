import java.util.Scanner;

public class problem11 {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        int correct= 0;
        int wrong=0;

        String[][] countries= new String[2][4];

        countries[0][0]="Bangladesh";
        countries[0][1]="Dhaka";
        countries[0][2]="Taka";
        countries[0][3]="Bangla";

        countries[1][0]="India";
        countries[1][1]="Delhi";
        countries[1][2]="Rupee";
        countries[0][0]="Hindi";

        System.out.println("What is the capital of "+ countries[0][0]);
        String capital= input.nextLine();
        if(capital== countries[0][1]){
            System.out.println("Well done!");
            correct++;
        }

        else{
            System.out.println("The correct answer should be "+ countries[0][1]);
            wrong++;
        }

        System.out.println("What is the currency of "+ countries[0][0]);
        String currency= input.nextLine();

        if(currency== countries[0][2])
        {
            System.out.println("Well done!");
            correct++;
        }
        else
        {
            System.out.println("The correct answer should be "+ countries[0][2]);
            wrong++;
        }


        System.out.println("What is the language of "+ countries[0][0]);
        String language= input.nextLine();
        if(language== countries[0][3])
        {
            System.out.println("Well done!");
            correct++;
        }
        else
        {
            System.out.println("The correct answer should be "+ countries[0][3]);
            wrong++;
        }

        //india

        System.out.println("What is the capital of "+ countries[1][0]);
        String capital1= input.nextLine();
        if(capital1== countries[1][1])
        {
            System.out.println("Well done!");
            correct++;
        }
        else
        {
            System.out.println("The correct answer should be "+ countries[1][1]);
            wrong++;
        }

        System.out.println("What is the currency of "+ countries[1][0]);
        String currency1= input.nextLine();
        if(currency1== countries[1][2])
        {
            System.out.println("Well done!");
            correct++;
        }
        else
        {
            System.out.println("The correct answer should be "+ countries[1][2]);
            wrong++;
        }

        System.out.println("What is the language of "+ countries[1][0]);
        String language1= input.nextLine();
        if(language1== countries[1][3])
        {
            System.out.println("Well done!");
            correct++;
        }
        else
        {
            System.out.println("The correct answer should be "+ countries[1][3]);
            wrong++;
        }

        System.out.println("Total correct answer: "+ correct);
        System.out.println("Total wrong answer: "+wrong);

        input.close();




    }
}
