import java.util.Scanner;

public class NoOfCandy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        int n = sc.nextInt();
        int k = 5;      
        int x = 10;

        if(n <= 0 || n > k) {
            System.out.println("INVALID INPUT");
            System.out.println("NUMBER OF CANDIES LEFT : " + x);
        } else if(n <= k) {
            System.out.println("NUMBER OF CANDIES SOLD: "+  n);
            x -= n;
            System.out.println("NUMBER OF CANDIES AVAILABLE : " + x);
            x += n;
            // System.out.println(x);
        } 
    }
}
