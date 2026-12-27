import java.util.*;

class  InvalidAgeException extends Exception
{
    public InvalidAgeException(String str)
    {
        super(str);
    }
}

public class exceptionHandling_task2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try
        {
            if(age > 0 && age < 150)
            {
                System.out.println("valid age");
            }
            else
            {
                throw new InvalidAgeException("Invalid age. Please enter an age between 0 and 150.");
            }
        }
        catch(InvalidAgeException e)
        {
            System.out.println(e.getMessage());
        }

    }
}