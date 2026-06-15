package string;

public class ReverseStr {
    public static void main(String[] args) {
        String s=new String("CodeCrafter");
        for(int i=s.length()-1;i>0;i--)
        {
            System.out.println(s.charAt(i));
        }
    }
}
