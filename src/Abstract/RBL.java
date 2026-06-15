package Abstract;

abstract class Bank
{

     void show()
    {
        System.out.println("Abstract data");
    }
}

public class RBL extends Bank  {
    void show(){
        System.out.println("Data display ");
    }
    public static void main(String[] args) {
        RBL r=new RBL();
        r.show();
    }
}
