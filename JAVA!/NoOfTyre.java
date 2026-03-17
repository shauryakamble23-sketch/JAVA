import java.util.Scanner;

public class NoOfTyre {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        
        int[] cars = new int[n];
        int[] bikes = new int[n];

        for(int i = 0; i < n; i++) {
            cars[i] = sc.nextInt();
            bikes[i] = sc.nextInt();
        }

        

        for(int i = 0; i < n; i++) {
            cars[i] = cars[i] * 4;
            bikes[i] = bikes[i] * 2;
            System.out.println(cars[i] + bikes[i]);
        }
    }
}
