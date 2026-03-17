import java.util.*;

public class Max {

    public static void main(String[] s) {

        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int arr[] = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        int ps1 = arr[0] * arr[1] * arr[size - 1];
        int ps2 = arr[size - 1] * arr[size - 2] * arr[size - 3];

        System.out.println(Math.max(ps1, ps2));
    }
}/*
	 1  -2 -8 4 and -1 4 3 2 that why we are using  logic first we sort the array --+ +++
*/