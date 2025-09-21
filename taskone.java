import java.util.*;

public class task1 {
    public static void main(String[] args) {
        Random num = new Random();
        Scanner obj = new Scanner(System.in);
        boolean retry = true;

        while (retry) {
            int number = num.nextInt(100) + 1; 
            int newnum = 0;
            int attempt = 0;

            System.out.println("Guess a number between 1 to 100");

            while (newnum != number) {
                System.out.print("Enter a number: ");
                newnum = obj.nextInt();
                attempt++;

                if (newnum < number) {
                    System.out.println("Too low!");
                } else if (newnum > number) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Correct! Attempts: " + attempt);
                }
            }

            System.out.println("Want to retry? (Yes/No): ");
            String will = obj.next();
            retry = will.equalsIgnoreCase("yes");
        }
        obj.close();
    }
}