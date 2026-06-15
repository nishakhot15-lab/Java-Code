package Interface;
interface Demo1
{
    void show();
}
public class Demo implements Demo1{
    public void show()
    {
        System.out.println("show method");
    }

    public static void main(String[] args) {
        Demo d=new Demo();
        d.show();
    }

}
