package Collecton;

import java.util.ArrayList;

public class Array1 {
    public static void main(String[] args) {
        ArrayList<Integer> a=new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(20);
        a.add(null);
        a.set(0,30);
        for(Integer i:a) {
            System.out.println(i);
        }

    }
}
