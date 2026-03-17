import java.util.Scanner;

public class ArmstrongRange {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();

        for(int i=a;i<=b;i++){
            int n=i,sum=0;

            while(n!=0){
                int d=n%10;
                sum+=d*d*d;
                n/=10;
            }

            if(sum==i)
                System.out.print(i+" ");
        }
    }
}