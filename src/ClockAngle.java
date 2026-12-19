import java.util.*;

public class ClockAngle {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Hour: ");
        int hour=sc.nextInt();

        System.out.print("Enter Minute: ");
        int minute=sc.nextInt();

        double hourAngle= (hour%12)*30 + minute*0.5;
        double minuteAngle= minute*6;

        double DiffAngle= Math.abs(hourAngle-minuteAngle);

        if(DiffAngle>180) {
            DiffAngle = 360 - DiffAngle;
        }

        System.out.println("Smaller Angle: "+ DiffAngle);
    }
}
