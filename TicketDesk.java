import java.util.Scanner;
public class TicketDesk {
    public static void main(String[] args) throws InterruptedException {

        //Declaration
        Scanner scanner = new Scanner(System.in);

        //variables to store customers Ticket in
        String[] ticket = new String[5];

        ticket[0]= "This is the 1st ticket";
        ticket[1]= "This is the 2nd ticket";
        ticket[2]= "This is the 3rd ticket";
        ticket[3]= "This is the 4th ticket";
        ticket[4]= "This is the 5th ticket";

        System.out.println(ticket[0]);
        System.out.println(ticket[1]);
        System.out.println(ticket[2]);
        System.out.println(ticket[3]);
        System.out.println(ticket[4]);

        //updated for the both of 1 and 2 tickets updates
        ticket[0]= "This the UPDATED ticket 1st";
        System.out.println(ticket[0]);
        ticket[1]= "This the UPDATED ticket 2nd";
        System.out.println(ticket[1]);
        //Delete ticket  4
        ticket[3]= " ";
        System.out.println(ticket[3]);


        System.out.println(ticket[0]);
        System.out.println(ticket[1]);
        System.out.println(ticket[2]);
        System.out.println(ticket[3]);
        System.out.println(ticket[4]);

    }
}




