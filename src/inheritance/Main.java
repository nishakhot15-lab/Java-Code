package inheritance;
class Superparent{
    public  void show()
    {
        System.out.println("super class");
    }
}
class Parent2 extends Superparent
{
     public void display()
    {

        System.out.println("parent");
    }
}

public class Main extends Parent2 {
    public static void main(String[] args) {
        Main m = new Main();
        m.display();
        m.show();
    }
}




