import java.util.Scanner;
import java.util.Random;

public class HighorLow {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rand = new Random();
        int playerNumber = 0;
        int computerNumber = rand.nextInt(11);

        String error = "";
        boolean done = false;
        do {
            System.out.println("Enter your number guess [1 2 3 4 5 6 7 8 9 10] ");

            if (in.hasNextDouble()) {

                playerNumber = in.nextInt();
                in.nextLine();
                done = true;
            } else {
                error = in.nextLine();
                System.out.println("\nYou said your amount was: " + error);
                System.out.println("You have to enter a valid amount");
            }

        } while (!done);

        if(playerNumber == computerNumber) {

            System.out.println("The computer number was " + computerNumber);
            System.out.println("\nYou win" );

        }

        if(playerNumber > computerNumber) {

            System.out.println("The computer number was " + computerNumber);
            System.out.println("\nToo high " );

        }

        if(playerNumber < computerNumber) {

            System.out.println("The computer number was " + computerNumber);
            System.out.println("\nToo low " );

        }
    }
}