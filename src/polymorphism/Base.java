 package polymorphism;
class BaseParent{
    void show()
    {
        System.out.println("Base parent method called...");
    }
}
public class Base extends BaseParent {
    void show()
    {
        System.out.println("Base method clled...");
    }

    public static void main(String[] args) {
        BaseParent parent=new BaseParent();
        parent.show();

        parent=new Base();
        parent.show();
    }
}
