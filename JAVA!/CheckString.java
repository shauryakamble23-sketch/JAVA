public class CheckString {
    public static void main(String[] args) {

        String s = "";

        if(s == null || s.isEmpty())
            System.out.println("Empty or Null");
        else
            System.out.println("Not Empty");
    }
}