import java.util.Scanner;
public class IncomeTaxProgressiveSlabCalculator {
    public static void main(String[] args) {

                Scanner sc = new Scanner(System.in);
                System.out.print("Annual Taxable Income: Rs ");
                double income = sc.nextDouble();

                double baseTax = 0;
                if (income <= 300000) {
                    baseTax = 0;
                }
                else if (income <= 700000) {
                    baseTax = (income - 300000) * 0.05;
                }
                else if (income <= 1200000) {
                    baseTax = (400000 * 0.05)
                            + (income - 700000) * 0.10;
                }
                else {
                    baseTax = (400000 * 0.05)
                            + (500000 * 0.10)
                            + (income - 1200000) * 0.15;
                }

                double cess = baseTax * 0.04;
                double totalTax = baseTax + cess;
                double netIncome = income - totalTax;
        System.out.println("Base Tax       : Rs " + baseTax);
        System.out.println("Cess (4%)      : Rs " + cess);
        System.out.println("Total Tax      : Rs " + totalTax);
        System.out.println("Net Take-Home  : Rs " + netIncome);

    }
}
