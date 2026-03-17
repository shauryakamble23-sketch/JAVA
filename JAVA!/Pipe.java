
import java.util.Scanner;
public class Pipe{
public static void main(String[] s)
{
	Scanner sc=new Scanner(System.in);
	int n= sc.nextInt();
	int m=sc.nextInt();
	int r=sc.nextInt();
	
	int arr1[]=new int[n];
	int arr2[]=new int[m];
	
	int ac1=0,ac2=0,diff,res;
	
	//System.out.println(n+" "+m+" "+r);
	
	for(int i=0; i<n; i++)
	{
		arr1[i]=sc.nextInt();
		ac1+=arr1[i]-r;
	}
	
	/*for(int i=0; i<n; i++)
	{
		System.out.println(arr1[i]);
	}*/
	
	for(int i=0; i<m; i++)
	{
		arr2[i]=sc.nextInt();
		ac2+=arr2[i]-r;
	}
	
	/*for(int i=0; i<m; i++)
	{
		System.out.println(arr2[i]);
	}*/
	
	if(ac1>ac2)
	{
		diff=ac1-ac2;
		res=(diff+r)*(-1);
		System.out.println(res);
	}
	else if(ac1<ac2)
	{
		diff=ac1-ac2;
		res=diff+r;
		System.out.println(res);
	}
	
	else
	{
		System.out.println("BALENCED");
	}
}

}