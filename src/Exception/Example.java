package Exception;

public class Example {
    public static void main(String[] args) {


        try {
            int a[] ={1, 2, 3, 4, 5,6} ;
            System.out.println(a[7]);

        }
        catch(ArrayIndexOutOfBoundsException e)
            {
                System.out.println(e);
            }

    }
}