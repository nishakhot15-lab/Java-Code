package Collecton;

import java.util.ArrayList;

public class Array2 {
    int id;
    String nm;
    Array2(int i,String n)
    {
        this.id=i;
        this.nm=n;
    }

    public static void main(String[] args) {
        Array2 a=new Array2(12,"siya");
        Array2 b=new Array2(12,null );
        Array2 c=new Array2(15,"radhe");
        ArrayList<Array2> d=new ArrayList<>();
        d.add(a);
        d.add(b);
        d.remove(c);
        for(Array2 i:d)
        {
            System.out.println("ID="+i.id+"Name"+i.nm);
        }


    }
}
