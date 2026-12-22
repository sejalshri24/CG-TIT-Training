import java.util.*;
public class CombinedAccessRightsChecker {
    static void getPermission(int code){
//        if((code & 1)!=0){
//            System.out.println("View: Yes");
//        }
//        else{
//            System.out.println("View: No");
//        }
//        if((code & 2)!=0){
//            System.out.println("Edit: Yes");
//        }
//        else{
//            System.out.println("Edit: No");
//        }
//
//        if((code & 4)!=0){
//            System.out.println("Delete: Yes");
//        }
//        else {
//            System.out.println("Delete: NO");
//        }


        String view= ((code & 1) !=0 ? "Yes" : "No");
        String edit= ((code & 2) !=0 ? "Yes" : "No");
        String delete= ((code & 4) !=0 ? "Yes" : "No");

        System.out.println("View: " + view);
        System.out.println("Edit: " + edit);
        System.out.println("Delete: " + delete);
    }
    public static void main (String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter code: ");
        int code=sc.nextInt();

        getPermission(code);
    }
}
