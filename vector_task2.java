import java.util.*;
public class vect_sort {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Vector<Integer> list = new Vector<>();
        for(int i = 0;i<n;i++)
        {
            list.add(sc.nextInt());
        }

        for(int i = list.size()-1;i>=0;i--)
        {
            System.out.print(list.get(i)+" ");
        }

        System.out.println();
        Collections.sort(list);

        for(int i = list.size()-1;i>=0;i--)
        {
            System.out.print(list.get(i)+" ");
        }

    }
}
