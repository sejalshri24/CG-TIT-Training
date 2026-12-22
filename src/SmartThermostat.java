import java.util.*;
public class SmartThermostat {
    static void getThermostatMode(char season, int temp) {
        if (season == 'S') {
            if (temp > 28) {
                System.out.println("Mode: High Cool");
            }
            else if (temp >= 23 && temp <= 28) {
                System.out.println("Mode: Eco Cool");
            }
            else {
                System.out.println("Mode: Fan Only");
            }
        }

        else if (season == 'W') {
            if (temp < 16) {
                System.out.println("Mode: High Heat");
            }
            else if (temp >= 16 && temp <= 22) {
                System.out.println("Mode: Eco Heat");
            }
            else {
                System.out.println("Mode: Fan Only");
            }
        }
        else {
            System.out.println("Invalid Season");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Season (S/W): ");
        char season = sc.next().toUpperCase().charAt(0);

        System.out.println("Enter Temperature: ");
        int temp = sc.nextInt();

        System.out.println("Season: " + (season == 'S' ? "Summer" : season == 'W' ? "Winter" : "Invalid"));
        System.out.println("Temp: " + temp + " C");
        getThermostatMode(season, temp);

    }
}

