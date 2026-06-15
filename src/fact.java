public class fact {
    public static void main(String[]args)
    {
        int fact=1;
        int n=5;
        for(int i=0;i<=n;i++)
        {
            fact*=i;
        }
        System.out.println("factorial="+fact);
    }
}
