import java.util.*;

class track
{
    Scanner sc = new Scanner(System.in);
    double d = sc.nextDouble();
    double s = sc.nextDouble();
}

class calories extends track
{
    void caloriesBurned()
    {
        double calculation = Math.round((7.0 * (d / 60.0) * 3.5 * (s / 3.0))*100.0)/100.0;
        System.out.println(calculation + " calories burned");
    }
}

public class inherDinesh
{
    public static void main(String[] args)
    {
        calories c1 = new calories();
        c1.caloriesBurned();
    }
}
