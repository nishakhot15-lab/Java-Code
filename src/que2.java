public class que2 {
    public static void main(String[]args)
    {
        int a[]=new int[5];
        a[0]=1;
        a[1]=2;
        a[2]=3;
        a[3]=4;
        a[4]=5;
        int sum=0;
        for(int i=0;i<5;i++)
        {
            sum +=a[i];
        }
        System.out.println("sum of array element="+sum);

    }
}
