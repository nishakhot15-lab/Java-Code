package Exception;

public class PropogationExcep {
    void m()throws Exception
    {
        int i=10/0;
        System.out.println(i);
    }
    void n()throws Exception
    {
        m();
    }
    void o() throws Exception
    {
        n();
    }

    public static void main(String[] args) throws Exception
    {

        PropogationExcep p=new PropogationExcep();
        p.o();
    }
}
