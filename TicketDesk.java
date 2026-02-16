import java.util.Scanner;
public class TicketDesk {
    public static void main(String[] args) throws InterruptedException {
        //Declare
        Scanner inputBuffObj = new Scanner(System.in);
        boolean keepRunning = true;

        //100 variables to store feedback
        String[] customerfeedbacks = new String[5];
        customerfeedbacks[0] = "This is the 1st feedback";
        customerfeedbacks[1] = "This is the 2nd feedback";
        customerfeedbacks[2] = "This is the 3rd feedback";
        customerfeedbacks[3] = "This is the 4th feedback";
        customerfeedbacks[4] = "This is the 5th feedback";

        System.out.println(customerfeedbacks[0]);
        System.out.println(customerfeedbacks[1]);
        System.out.println(customerfeedbacks[2]);
        System.out.println(customerfeedbacks[3]);
        System.out.println(customerfeedbacks[4]);

        customerfeedbacks[2] = "This is the MODIFIED feedback";
        System.out.println(customerfeedbacks[2]);

        //input
        //   while (keepRunning) {
        //      System.out.print("Please enter your comment");
        //      String customerInput = inputBuffObj.nextLine();
        // }


    }
}
