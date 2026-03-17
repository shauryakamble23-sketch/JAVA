import java.util.Scanner;
class Candies{
public static void main(String[] s)
{
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int c=sc.nextInt(); // candies sold
	int k=sc.nextInt();// max candies
	
	
		if(c<=k && c>0)
		{
			System.out.println("NO of Candies Sold"+c);
			System.out.println("NO of Candies Available"+(c-n));
			n=n+c;
		}
		else
		{
			System.out.println("INvalid Input");
			System.out.println("No of Candies Left"+n);
		}
	
}
}