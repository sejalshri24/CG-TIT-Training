import java.util.*;
public class WarehouseFourCorner {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Coordinate (x1,y1,x2,y2,x3,y3,x4,y4) : ");
        int x1 = sc.nextInt(), y1 = sc.nextInt(),
                x2 = sc.nextInt(), y2 = sc.nextInt(),
                x3 = sc.nextInt(), y3 = sc.nextInt(),
                x4 = sc.nextInt(), y4 = sc.nextInt();

        int width = Math.min(x2,x4)-Math.max(x1,x3);
        int height = Math.min(y2,y4)-Math.max(y1,y3);

        int area = width*height;
        if (width > 0 && height > 0) {
            System.out.println("Zones Overlap: Yes");
        }
        else {
            System.out.println("Zones Overlap: No");
        }
        System.out.println("Overlap Area: "+ area);
    }
}
