import java.util.*;

public class UpperLowerCase{

public static void upperlowercase(String str)
{
	int uppercount=0, lowercount=0;
	
	for(int i=0; i<str.length()-1; i++)
	{
		if(Character.isUpperCase(str.charAt(i)))
		{
			uppercount++;
		}
		else
		{
			lowercount++;
		}
	}
	
	if(uppercount>lowercount)
	{
		System.out.println(str.toUpperCase());
	}
	else{
		System.out.println(str.toLowerCase());
	}
	
}
public static void main(String[] s)
{
	Scanner sc=new Scanner(System.in);
	String str=sc.next();
	upperlowercase(str);
}

}