public class pattern{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);

    int n=sc.nextInt();

    for(int i=1; i<=n; i++)
    {
        for(int j=1; j<=n; j++)
        {
            System.out.println(j+" ");
        }
        System.out.println();
    }
}

}/* 12345
    12345 */


public class pattern{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);

    int n=sc.nextInt();

    for(int i=1; i<=n; i++)
    {
        for(int j=1; j<=n; j++)
        {
            System.out.println((char)(j+64)+" ");
        }
        System.out.println();
    }
}
}/*A B C D
   A B C D */





public class pattern{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);

    int n=sc.nextInt();

    for(int i=1; i<=n; i++)
    {
        for(int j=1; j<=n; j++)
        {
            System.out.println((char)(j+96)+" ");
        }
        System.out.println();
    }
}   
}
/* a b c d
 * a b c d
 */




 public class pattern{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);

    int n=sc.nextInt();

    for(int i=1; i<=n; i++)
    {
        for(int j=1; j<=n; j++)
        {
            System.out.println(i+" ");
        }
        System.out.println();
    }
}
}/* 1 1 1 1
     2 2 2 2 */


public class pattern{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);

    int n=sc.nextInt();

    for(int i=1; i<=n; i++)
    {
        for(int j=1; j<=i; j++)
        {
            System.out.println("*"+" ");
        }
        System.out.println();
    }
}}
/* 
   *
   * *
   * * *
 */
    


 public class pattern{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);

    int n=sc.nextInt();

    for(int i=1; i<=n; i++)
    {
        for(int j=1; j<=i; j++)
        {
            System.out.println((char) (j+64)+" ");
        }
        System.out.println();
    }
}
 }
/*
 * A
 * A B
 * A B C
 */

public class pattern{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);

    int n=sc.nextInt();

    for(int i=1; i<=n; i++)
    {
        for(int j=1; j<=n+1-i; j++)
        {
            System.out.println("*"+" ");
        }
        System.out.println();
    }
}}

/*
* * * *
* * *
* *
*

*/






public class pattern{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);

    int n=sc.nextInt();

    int a=n; // no of strat to be printed in each line

    for(int i=1; i<=n; i++)
    {
        for(int j=1; j<=a; j++)
        {
            System.out.println("*"+" ");
        }
        a--;
        System.out.println();
    }
}}

/*
* * * *
* * *
* *
*

*/



public class pattern{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);

    int n=sc.nextInt();
    int m=sc.nextInt();



    for(int i=1; i<=n; i++)
    {
        for(int j=1; j<=m; j++)
        {   if (i==1 || i==n || j==1 || j==m ) 
                System.out.println("* ");
            else 
                    System.out.println(" ");
        }
        System.out.println();
    }
}
}

/*

* * * *
*     *
* * * *
*/



 