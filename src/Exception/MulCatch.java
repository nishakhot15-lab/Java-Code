package Exception;

public class MulCatch {
    public static void main(String[] args) {
        try {
            int i=10/0;
            System.out.println(i);
        }
        catch(NullPointerException e)
        {
            System.out.println(e);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
