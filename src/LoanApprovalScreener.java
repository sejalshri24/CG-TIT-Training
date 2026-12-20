import java.util.*;

public class LoanApprovalScreener {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Score: ");
        int score = sc.nextInt();

        System.out.print("Enter income: ");
        int income = sc.nextInt();

        System.out.print("Enter DebtRatio: ");
        double debtRatio = sc.nextDouble();

        if (score < 600) {
            System.out.println("Rejected");
        }
        else if (score >= 750 && debtRatio <= 40) {
            System.out.println("Approved (Prime 9.0%)");
        }
        else if (score >= 600 && score <= 749 && debtRatio <= 35 && income >= 400000) {
            System.out.println("Approved (Standard 11.5%)");
        }
        else {
            System.out.println("Manual Review");
        }
    }
}
