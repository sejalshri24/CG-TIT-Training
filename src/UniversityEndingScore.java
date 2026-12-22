import java.util.*;
public class UniversityEndingScore {
    static void getScore(int sub1, int sub2, int sub3){
        double percentage = (sub1 + sub2 + sub3) / 300.0 * 100;
        double score = percentage / 10.0;

        if (sub1 < 40 || sub2 < 40 || sub3 < 40 || score < 4.0) {
            System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: Fail", percentage, score);
        }
        else if (score >= 8.5 && sub1 >= 50 && sub2 >= 50 && sub3 >= 50) {
            System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: First Division with Distinction", percentage, score);
        }
        else if (score >= 6.0) {
            System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: First Division", percentage, score);
        }
        else if (score >= 4.0) {
            System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: Pass", percentage, score);
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter marks of three subjects:");

        int sub1 = sc.nextInt();
        int sub2 = sc.nextInt();
        int sub3 = sc.nextInt();

        getScore(sub1, sub2, sub3);

    }
}
