import java.util.Scanner;
public class FreightCargoMultiZoneDistance {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().charAt(0);

        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Is Cargo Hazardous (true/false): ");
        boolean hazardous = sc.nextBoolean();

        System.out.print("Is Priority Service Required (true/false): ");
        boolean priority = sc.nextBoolean();

        double rate = 0;
        double baseCharge;
        double heavyFee = 0;
        double hazardFee = 0;
        double total;


        if (zone == 'N') {
            rate = 12;
        }
        else if (zone == 'S') {
            rate = 15;
        }
        else if (zone == 'E') {
            rate = 18;
        }
        else if (zone == 'W') {
            rate = 14;
        }

        baseCharge = weight * rate;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if (hazardous == true) {
            hazardFee = 500;
        }

        total = baseCharge + heavyFee + hazardFee;

        if (priority == true) {
            total = total * 1.25;
        }

        System.out.println("Zone Base Charge  : Rs " + baseCharge);
        System.out.println("Heavy Fee (10%)   : Rs " + heavyFee);
        System.out.println("Hazard Escort Fee : Rs " + hazardFee);
        System.out.println("Priority Total    : Rs " + total);
    }
}





















// create a git repo name is as CG TIT Training