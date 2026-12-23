import java.util.*;
public class TrainArrival {
    static void getArrivalTime(int hour, int minute, int duration) {

        int totalMinutes = (hour * 60) + minute + duration;

        int days = totalMinutes / 1440;

        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;

        int arrivalMinute = remainingMinutes % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)", arrivalHour, arrivalMinute, days);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter departure hour:");
        int hour = sc.nextInt();

        System.out.println("Enter departure minute:");
        int minute = sc.nextInt();

        System.out.println("Enter travel duration in minutes:");
        int duration = sc.nextInt();

        getArrivalTime(hour, minute, duration);
    }
}
