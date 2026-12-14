public class BankAccountManagement {
    String accountholdername;
    int accountnumber;
    double  balance;

    BankAccountManagement()
    {
        accountholdername = "Unknown";
        accountnumber = 0;
        balance = 0.0;
    }

    BankAccountManagement(String name, int accno, double bal)
    {
        accountholdername = name;
        accountnumber = accno;
        balance = bal;
    }

    void accountdetails()
    {
        System.out.println("Account holder name:"+accountholdername);
        System.out.println("Account number:"+accountnumber);
        System.out.println("Account balance:"+balance);
    }

    public static void main(String[] args)
    {
        BankAccountManagement account1 = new BankAccountManagement();
        BankAccountManagement account2 = new BankAccountManagement("teja",20261326,5000);

        account1.accountdetails();
        account2.accountdetails();
    }
}
