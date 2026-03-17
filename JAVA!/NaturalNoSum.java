import java.util.Scanner;
public class NaturalNoSum{
public static void main(String [] a)
{

Scanner sc=new Scanner(System.in);
int no=sc.nextInt();
int sum=0;
for (int i=1; i<=no; i++)
{
	sum=sum+i;
	
}
System.out.println("Natural Number Sum "+sum);
}
}