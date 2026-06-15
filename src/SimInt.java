import java.util.Scanner;

public class SimInt {
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter principle=");
        int p=sc.nextInt();
        System.out.println("enter rate=");
        int r=sc.nextInt();
        System.out.println("enter time=");
        int t=sc.nextInt();
        int simInt=(p*r*t)/100;
        System.out.println("Simple interest="+simInt);

    }
}
