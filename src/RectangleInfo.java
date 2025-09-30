import java.util.Scanner;

public class RectangleInfo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double width = 0;
        double length = 0;
        double area = 0;
        double perimeter = 0;
        double pythag = 0;
        double diagonal = 0;

        String error = "";
        boolean done = false;
        do {
            System.out.println("Enter the length of your rectangle: ");

            if (in.hasNextDouble()) {

                length = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                error = in.nextLine();
                System.out.println("\nYou said your amount was: " + error);
                System.out.println("You have to enter a valid amount");
            }

        } while (!done);
        do {
            System.out.println("Enter the width of your rectangle: ");

            if (in.hasNextDouble()) {

                width = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                error = in.nextLine();
                System.out.println("\nYou said your amount was: " + error);
                System.out.println("You have to enter a valid amount");
            }

        } while (!done);

        area = length * width;
        perimeter = (length * 2) + (width * 2);
        pythag = (length*length) + (width * width);
        diagonal = Math.sqrt(pythag);

        System.out.println("The area of the rectangle is " + area);
        System.out.println("The perimeter of the rectangle is " + perimeter);
        System.out.println("The diagonal of the rectangle is " + diagonal);

    }
}