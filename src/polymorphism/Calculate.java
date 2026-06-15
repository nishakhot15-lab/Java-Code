package polymorphism;

public class Calculate {
    int add(int a,int b)
    {
        return a+b;
    }
    int add(int a,int b,int c)
    {
        return a+b+c;
    }
    float add(float a,float b)
    {
        return a+b;
    }

    public static void main(String[] args) {
        Calculate c=new Calculate();
        System.out.println("add 2:" +c.add(15,8));
        System.out.println("add 3:"+c.add(15,8,2));
        System.out.println("add float:"+c.add(12.9f,12.1f));
    }
}

