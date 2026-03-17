import java.util.*;
public class Palindrome{

public static int isPalindrome(char[] inputstr, int len)
{
	int  left=0,right=len-1;
	
	while(left<=right)
	{	
	if(inputstr[left]==inputstr[right])
	{
		left++;
		right--;
		
	}
	else
	{
		return 0;
	}
	
	//return 1;
	}
	return 1;
}
  public static void main(String[] s)
{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter String");
	String str=sc.next();
	System.out.println("Enter length of String ");
	int len=sc.nextInt();
	System.out.println(isPalindrome(str.toCharArray(),len));
	
}

}