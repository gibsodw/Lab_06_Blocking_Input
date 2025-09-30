import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double gallons = 0;
        double miles = 0;
        double price = 0;
        double mpg = 0;
        double cost = 0;
        String error = "";
        boolean done = false;
        do
        {
            System.out.println("Enter the number of gallons your car holds: ");

            if(in.hasNextDouble()){

                gallons = in.nextDouble();
                in.nextLine();
                done = true;
            }else
            {
                error = in.nextLine();
                System.out.println("\nYou said your amount was: " + error);
                System.out.println("You have to enter a valid amount" );
            }

        }while(!done);
        do
        {
            System.out.println("Enter the number of miles your car can drive per gallon: ");

            if(in.hasNextDouble()){

                miles = in.nextDouble();
                in.nextLine();
                done = true;
            }else
            {
                error = in.nextLine();
                System.out.println("\nYou said your amount was: " + error);
                System.out.println("You have to enter a valid amount" );
            }

        }while(!done);
        do
        {
            System.out.println("Enter the price of gas per gallon: ");

            if(in.hasNextDouble()){

                price = in.nextDouble();
                in.nextLine();
                done = true;
            }else
            {
                error = in.nextLine();
                System.out.println("\nYou said your amount was: " + error);
                System.out.println("You have to enter a valid amount" );
            }

        }while(!done);

        mpg = gallons * miles;
        cost = price * 100;

        System.out.println("The total cost of a 100 mile trip would be " + cost);
        System.out.println("The total distance you can drive is " + mpg);

    }
}