package Exception;

public class Vote {
    public static void main(String[] args) throws Exception
    {
            int age = 17;
            if (age <= 18)
            {
                throw new Exception("Not valid for vote");
            }
            else
            {
                System.out.println("Valid for vote");
            }
    }

}

