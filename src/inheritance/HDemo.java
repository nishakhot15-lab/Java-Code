package inheritance;
class DemoParent{
    void demo()
    {
        System.out.println("Parent...");
    }

}
class DemoChild1 extends DemoParent
{
    void child1()
    {
        System.out.println("Child1..");
    }
}
class DemoChild2 extends DemoParent
{
    void child2()
    {
        System.out.println("Child2...");
    }
}
public class HDemo {
    public static void main(String[] args) {
        DemoChild1 c1=new DemoChild1();
        c1.child1();
        c1.demo();
        DemoChild2 c2=new DemoChild2();
        c2.child2();
        c2.demo();
    }
}
