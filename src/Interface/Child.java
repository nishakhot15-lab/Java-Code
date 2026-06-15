package Interface;
interface Circle
{
    void area(float r);
}
interface Square
{
    void area(int s);
}
public class Child implements Circle,Square {
    public void area(float r)
    {
        System.out.println("Area Of Circle="+3.14*r*r);
    }
    public void area(int s)
    {
        System.out.println("Area Of square="+s*4);
    }

    public static void main(String[] args) {
        Child c=new Child();
        c.area(12.2f);
        c.area(12);
    }

}
