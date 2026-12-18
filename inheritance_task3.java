import java.util.*;

class book
{
    Scanner sc = new Scanner(System.in);
    String title = sc.nextLine();
    String author = sc.nextLine();
}

class fiction extends book
{
    fiction()
    {
        genre = "Fantasy";
    }
    String genre;
}

class fantasy extends fiction
{
    int daysLate = sc.nextInt();
    void fine()
    {
        double amount = daysLate * 0.5;
        System.out.println("Fine amount: Rs." + amount);
    }
}

class inherSharon
{
    public static void main(String[] args)
    {
        fantasy f1 = new fantasy();
        f1.fine();
    }
}
