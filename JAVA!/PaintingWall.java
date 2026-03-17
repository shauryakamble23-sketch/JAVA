import java.util.*;

class PaintingWall{
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of interior wall: ");
        int intWall = sc.nextInt();
        System.out.println("Enter number of exterior wall: ");
        int extWall = sc.nextInt();

        float ans = 0;
        

        for(int i = 1; i < intWall; i++) {
            float temp = sc.nextFloat();
            ans += (18 * temp);
        }

        for(int i = 1; i < extWall; i++) {
            float temp = sc.nextFloat();
            ans += (18 * temp);
        }


        // System.out.println("Cost is : " + ans + "INR");
        System.out.println("Total estimate Cost: ");
        System.out.printf(format: "%.1f", ans);
    }
}