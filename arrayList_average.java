import java.util.*;
public class arrayList_average {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Double> numbers = new ArrayList<>();
        double sum = 0;
        for(int i = 0; i<n;i++)
        {
            double num = sc.nextDouble();
            numbers.add(num);
            sum = sum + num;
        }
        double average = sum / (double)n;
        System.out.println("Average of the list: " + average);
    }
}
