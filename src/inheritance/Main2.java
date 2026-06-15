package inheritance;
class SuperParent1{
    void show()
    {
        System.out.println("super class");
    }
}
class Parent1 extends SuperParent1 {
    void display()
    {
        System.out.println("parent");
    }
}
public class Main2 extends Parent1 {
    public static void main(String[] args) {
        Main2 m=new Main2();
        m.show();
        m.display();
    }
}
