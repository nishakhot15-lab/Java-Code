public class Reverse {
    public static void main(String[] args) {
        int[] a={10,20,30,40};
        int s=0;
        int e=a.length-1;
        while(s<e)
        {
            int temp;
            temp=a[s];
            a[s]=a[e];
            a[e]=temp;
            e--;
            s++;
        }
        for(int i=0;i<4;i++)
        {
            System.out.println(a[i]);
        }
    }
}
