package polymorphism;

public class Circle {
    int circle1(int r)
    {
        return r*2;
    }
    double circle1 (float r )
    {
        return 3.14*r*r;
    }

    public static void main(String[] args) {
        Circle c=new Circle();
        System.out.println("Diameter:"+c.circle1(12));
        System.out.println("Area:"+c.circle1(10.5f));
            }
}
