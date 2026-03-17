import java.util.*;

public class DiagonalDifference0fMatrix{

public static void main(String[] s)
{
	//System.out.println("Hello");
	
	
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Your Row and col");
	int row=sc.nextInt();
	int col=sc.nextInt();
	int[][] Matrix=new int[row][col];
	
	for (int i=0; i<row; i++)
	{
		for (int j=0; j<col; j++)
		{
			Matrix[i][j]=sc.nextInt();
		}
	}
	System.out.println("Your Row and col are");
	for (int i=0; i<row; i++)
	{
		for (int j=0; j<col; j++)
		{
			System.out.print(Matrix[i][j]+ " ");
		}
		System.out.println();
	}
	
	int leftD=0, rightD=0;
	for (int i=0; i<row; i++)
	{
		leftD+=Matrix[i][i];
	}
	for (int i=0; i<row; i++)
	{
		rightD+=Matrix[i][col-1-i];
	}
	System.out.println(Math.abs(leftD-rightD));
}
}