import java.util.*;

abstract class bankingAccount
{
    Scanner sc = new Scanner(System.in);
    final int accountNumber;
    String holderName;
    double balance;
    abstract void calculateInterest();

    bankingAccount()
    {
        accountNumber = sc.nextInt();
        holderName = sc.nextLine();
        balance = sc.nextDouble();
    }
}

class savingsAccount extends bankingAccount
{
    double interestRate = sc.nextDouble();
    savingsAccount()
    {
        super();
    }
    void calculateInterest()
    {
        double interest = (balance * interestRate)/ 100;
        System.out.println("Interest: " + interest);
    }

    void display()
    {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
    }
    
}

class currentAccount extends bankingAccount
{
    double interestRate = sc.nextDouble();
    currentAccount()
    {
        super();
    }
    void calculateInterest()
    {
        double interest = (balance * interestRate)/ 100;
        System.out.println("Interest: " + interest);
    }

     void display()
    {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
    }
}

final class bank
{
    Scanner sc = new Scanner(System.in);
    String bankName = sc.nextLine();
}

class abstract_task1
{
    public static void main(String[] args)
    {
        savingsAccount sa = new savingsAccount();
        sa.display();
        sa.calculateInterest();

        currentAccount ca = new currentAccount();
        ca.display();
        ca.calculateInterest();
    }
}

