import java.util.*;

class  InvalidAmountException extends Exception
{
    public InvalidAmountException(String str)
    {
        super(str);
    }
}

class  InsufficientBalanceException extends Exception
{
    public InsufficientBalanceException(String str)
    {
        super(str);
    }
}

public class exceptionHandling_task4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        double d = sc.nextDouble();
        double d1 = sc.nextDouble();
        try
        {
            if(d < 0)
            {
                throw new InvalidAmountException("Invalid amount. Please enter a positive initial balance.");
            }
            else if (d1 < 0)
            {
                double newbalance = d + d1;
                if(newbalance < 0)
                {
                    throw new InsufficientBalanceException("Insufficient balance. Transaction cannot be completed.");
                }
                else
                {
                    System.out.println("Transaction successful. New balance: " + newbalance);
                }
            }
            else
            {
                double newbalance = d + d1;
                System.out.println("Transaction successful. New balance: " + newbalance);
            }
        }
        catch(InvalidAmountException e)
        {
            System.out.println(e.getMessage());
        }
        catch(InsufficientBalanceException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
