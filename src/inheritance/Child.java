package inheritance;

import java.sql.SQLOutput;

class Parent
{
    public int add(int a,int b)
    {
        System.out.println(a+b);
        return 0;
    }
}
public class Child extends Parent{

    public static void main(String[] args) {
        Child c=new Child();
        c.add(1,2);

    }
}
