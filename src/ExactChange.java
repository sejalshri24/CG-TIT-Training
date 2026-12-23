import java.util.*;
public class ExactChange {
    static void getChange(int paid, int ticketFare){
        int [] notes={500,200,100,50,10,5,1};
        int changes= paid-ticketFare;
        System.out.println("Change Owed: " + changes);

        for (int i = 0; i < notes.length; i++) {
            int count = changes / notes[i];
            if (count > 0) {
                System.out.println(notes[i] + "x" + count);
            }
            changes = changes % notes[i];
        }
    }
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter paid amount: ");
    int paid = sc.nextInt();
    System.out.println("Enter ticketFare: ");
    int ticketFare =sc.nextInt();

    getChange(paid, ticketFare);
    }
}
