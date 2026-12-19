import java.util.Scanner;
public class DateRolloverCalculator {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Day: ");
            int day = sc.nextInt();

            System.out.print("Enter Month: ");
            int month = sc.nextInt();

            System.out.print("Enter Year: ");
            int year = sc.nextInt();
            int daysInMonth = 0;

            if (month == 1 || month == 3 || month == 5 ||
                    month == 7 || month == 8 || month == 10 ||
                    month == 12) {

                daysInMonth = 31;
            }
            else if (month == 4 || month == 6 ||
                    month == 9 || month == 11) {

                daysInMonth = 30;
            }
            else if (month == 2) {

                daysInMonth = 28;
            }

            if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {

                if (month == 2) {
                    daysInMonth = 29;
                }
            }

            if (day < daysInMonth) {
                day = day + 1;
            }
            else {
                day = 1;
                if (month == 12) {
                    month = 1;
                    year = year + 1;
                }
                else {
                    month = month + 1;
                }
            }
            System.out.println("Next Date: " + day + "-" + month + "-" + year);
        }
}
