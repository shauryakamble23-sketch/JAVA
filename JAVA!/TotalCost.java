/*import java.util.Scanner;

public class TotalCost{
public static void main(String[] s)
{
	Scanner sc=new Scanner(System.in);

	int r1 = sc.nextInt();
	int n  = sc.nextInt();
	int r2 = sc.nextInt();
	int x  = sc.nextInt();

	int total = (x + 59) / 60;

	System.out.println(total);
}
}*/


import java.util.Scanner;

public class TotalCost {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int r1 = sc.nextInt();
        int n  = sc.nextInt();
        int r2 = sc.nextInt();
        int x  = sc.nextInt();

        int totalHours = (x + 59) / 60;

        int cost;

        if (totalHours <= n) {
            cost = totalHours * r1;
        } 
        else {
            cost = (n * r1) + ((totalHours - n) * r2);
        }

        System.out.println(cost);
    }
}