import java.util.Scanner;
public class Arr{
	public static void main(String[] s)
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		
		for(int i=0; i<arr.length; i++)
		{
			arr[i]=sc.nextInt();
			
		}
		
		for(int i=0; i<arr.length; i++)
		{
			if(i%10!=0)
			System.out.println(arr[i]);
		}
		
		for(int j=0; j<arr.length; j++)
		{
			if(j%10==0)
			System.out.println(arr[j]);
		}
	}
}

/*
	5
10 7 4 5 20
7
4
5
20
10

*
/