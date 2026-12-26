import java.util.*;

abstract class Series
{
    abstract void nextTerm();
}

class GeometricSeries extends Series 
{
    void nextTerm()
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int r = sc.nextInt();
        int n = sc.nextInt();

        for(int i = 0;i<n;i++)
        {
            int term = a*(int)Math.pow(r,i);
            System.out.print(term + " ");
        }
    }
}

public class abstract_task2
{
    public static void main(String[] args)
    {
        Series series = new GeometricSeries();
        series.nextTerm();
    }
}

