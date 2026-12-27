import java.util.Scanner;

class  InvalidPositiveNumberException extends Exception
{
    public InvalidPositiveNumberException(String str)
    {
        super(str);
    }
}

public class exceptionHandling_task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        try {
            if (num > 0) 
            {
                System.out.println("valid positive number");
            } 
            else 
            {
                throw new InvalidPositiveNumberException("Invalid integer. Please enter a positive number.");
            }
        } catch (InvalidPositiveNumberException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
