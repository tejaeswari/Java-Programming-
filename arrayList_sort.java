import java.util.*;

public class array_increasing
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter number of elements in the arraylist: ");
        int n = sc.nextInt();

        ArrayList<Integer> numbers = new ArrayList<>();

        for(int i = 0; i < n; i++)
        {
            numbers.add(sc.nextInt());
        }

        System.out.println("The elements in the arraylist are: " + numbers);

        ArrayList<Integer> newlist = new ArrayList<>();
        
        newlist.add(0 , numbers.get(0));

        for(int i = 1; i < n; i++)
        {
            if(numbers.get(i) > newlist.get(newlist.size()-1))
            {
                newlist.add(numbers.get(i));
            }
        }

        System.out.println("The increasing elements in the arraylist are: " + newlist);

    }
}