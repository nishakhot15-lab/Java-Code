package Exception;

public class CustomException extends Exception{
    public static void main(String[] args) throws CustomException
    {
        int age=19;
        if(age<=18)
        {
            throw new CustomException();
        }
        else {
            System.out.println("age is valid");
        }

    }
}
