import java.util.Arrays;
import java.util.Scanner;

public class Employee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int pos1 = 0;
        int pos2 = 0;
        Arrays.sort(arr);

        pos1 = (arr[0] * arr[1] * arr[n - 1]);
        pos2 = (arr[n -1] * arr[n -2] * arr[n -3]);

        System.out.println(Math.max(pos1, pos2));

    }
}
