public class SecondL {
    public static void main(String[] args) {
        int[] a={6,8,9,7};
        int maxIndex=0;
        for(int i=0;i<a.length-1;i++)
        {
            if(a[i]>=a[maxIndex])
            {
                maxIndex=i;

            }
            int maxElement=a[maxIndex];

        }
        a[maxIndex]=0;
        int secondMax=a[0];


        for(int i=0;i<a.length-1;i++)
        {
            if(a[i]>a[maxIndex])
            {
                maxIndex=i;
                secondMax=a[i];

            }

        }
        System.out.println("Second Largest:"+secondMax);

    }
}
