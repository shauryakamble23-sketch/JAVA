import java.util.Scanner;

public class VowelCount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();

        int v=0,c=0;

        for(char ch : s.toLowerCase().toCharArray()){
            if(ch>='a' && ch<='z'){
                if("aeiou".indexOf(ch)!=-1)
                    v++;
                else
                    c++;
            }
        }

        System.out.println("Vowels: "+v);
        System.out.println("Consonants: "+c);
    }
}